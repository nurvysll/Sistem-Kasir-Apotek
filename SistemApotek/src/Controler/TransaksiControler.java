package Controler;

import Model.ItemKeranjang;
import Model.Pembayaran;
import Model.Transaksi;
import java.sql.*;
import java.sql.Date;
import java.time.*;
import java.util.*;

public class TransaksiControler {

    public List<Object[]> cariObat(String kata) throws TransaksiException {
        List<Object[]> hasil = new ArrayList<>();
        String pola = "%" + (kata == null ? "" : kata.trim()) + "%";

        try (Connection con = koneksiDB.getCon();
             PreparedStatement ps = con.prepareStatement(
                "SELECT kode_obat, nama_obat, harga, stok, kadaluarsa "
                + "FROM obat WHERE nama_obat LIKE ? OR kode_obat LIKE ? "
                + "ORDER BY nama_obat")) {

            ps.setString(1, pola);
            ps.setString(2, pola);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    hasil.add(new Object[]{
                        rs.getString("kode_obat"),
                        rs.getString("nama_obat"),
                        rs.getDouble("harga"),
                        rs.getInt("stok"),
                        keLocalDate(rs.getDate("kadaluarsa"))
                    });
                }
            }

        } catch (Exception e) {
            throw new TransaksiException(
                "Gagal mengambil data obat: " + e.getMessage(), e);
        }

        return hasil;
    }

    public void simpan(Transaksi t) throws TransaksiException {
        if (t == null || t.getItems() == null || t.getItems().isEmpty()) {
            throw new TransaksiException("Keranjang masih kosong.");
        }

        Pembayaran pembayaran;

        try {
            pembayaran = Pembayaran.dari(t.getMetode());
        } catch (IllegalArgumentException e) {
            throw new TransaksiException(e.getMessage());
        }

        Connection con = null;

        try {
            con = koneksiDB.getCon();
            con.setAutoCommit(false);

            for (ItemKeranjang item : t.getItems()) {
                cekDanIsiItem(con, item);
            }

            double total = t.hitungTotal();
            double bayar = pembayaran.butuhKembalian() ? t.getBayar() : total;

            if (!pembayaran.cukup(total, bayar)) {
                throw new TransaksiException(
                    "Uang yang dibayarkan kurang dari total belanja.");
            }

            double kembalian = pembayaran.hitungKembalian(total, bayar);
            LocalDateTime sekarang = LocalDateTime.now();

            int idBaru = simpanHeader(
                con, t, pembayaran, total, bayar, kembalian, sekarang);

            for (ItemKeranjang item : t.getItems()) {
                simpanDetail(con, idBaru, item);
                kurangiStok(con, item);
            }

            con.commit();

            t.setId(idBaru);
            t.setTanggal(sekarang);
            t.setBayar(bayar);
            t.setKembalian(kembalian);

        } catch (TransaksiException e) {
            batalkan(con);
            throw e;

        } catch (Exception e) {
            batalkan(con);
            throw new TransaksiException(
                "Gagal menyimpan transaksi: " + e.getMessage(), e);

        } finally {
            tutup(con);
        }
    }

    private void cekDanIsiItem(Connection con, ItemKeranjang item)
            throws SQLException, TransaksiException {

        try (PreparedStatement ps = con.prepareStatement(
            "SELECT nama_obat, harga, stok, kadaluarsa "
            + "FROM obat WHERE kode_obat = ? FOR UPDATE")) {

            ps.setString(1, item.getKodeObat());

            try (ResultSet rs = ps.executeQuery()) {

                if (!rs.next()) {
                    throw new TransaksiException(
                        "Obat dengan kode " + item.getKodeObat()
                        + " tidak ditemukan.");
                }

                String nama = rs.getString("nama_obat");
                double harga = rs.getDouble("harga");
                int stok = rs.getInt("stok");
                LocalDate kadaluarsa = keLocalDate(rs.getDate("kadaluarsa"));

                if (kadaluarsa != null
                        && kadaluarsa.isBefore(LocalDate.now())) {
                    throw new TransaksiException(
                        nama + " sudah kadaluarsa (" + kadaluarsa
                        + "), tidak boleh dijual.");
                }

                if (stok < item.getJumlah()) {
                    throw new TransaksiException(
                        "Stok " + nama + " tidak cukup (tersedia " + stok
                        + ", diminta " + item.getJumlah() + ").");
                }

                item.setNamaObat(nama);
                item.setHarga(harga);
            }
        }
    }

    private int simpanHeader(Connection con, Transaksi t, Pembayaran p,
            double total, double bayar, double kembalian,
            LocalDateTime waktu) throws SQLException {

        try (PreparedStatement ps = con.prepareStatement(
            "INSERT INTO transaksi "
            + "(tanggal, id_kasir, total, metode, bayar, kembalian) "
            + "VALUES (?,?,?,?,?,?)",
            Statement.RETURN_GENERATED_KEYS)) {

            ps.setTimestamp(1, Timestamp.valueOf(waktu));
            ps.setInt(2, t.getIdKasir());
            ps.setDouble(3, total);
            ps.setString(4, p.getMetode());
            ps.setDouble(5, bayar);
            ps.setDouble(6, kembalian);

            ps.executeUpdate();

            try (ResultSet kunci = ps.getGeneratedKeys()) {
                if (kunci.next()) {
                    return kunci.getInt(1);
                }
            }
        }

        throw new SQLException("ID transaksi tidak berhasil dibuat.");
    }

    private void simpanDetail(Connection con, int idTransaksi,
            ItemKeranjang item) throws SQLException {

        try (PreparedStatement ps = con.prepareStatement(
            "INSERT INTO detail_transaksi "
            + "(id_transaksi, kode_obat, jumlah, harga_satuan, subtotal) "
            + "VALUES (?,?,?,?,?)",
            Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, idTransaksi);
            ps.setString(2, item.getKodeObat());
            ps.setInt(3, item.getJumlah());
            ps.setDouble(4, item.getHarga());
            ps.setDouble(5, item.getSubtotal());

            ps.executeUpdate();

            try (ResultSet kunci = ps.getGeneratedKeys()) {
                if (kunci.next()) {
                    item.setIdDetail(kunci.getInt(1));
                }
            }
        }
    }

    private void kurangiStok(Connection con, ItemKeranjang item)
            throws SQLException, TransaksiException {

        try (PreparedStatement ps = con.prepareStatement(
            "UPDATE obat SET stok = stok - ? "
            + "WHERE kode_obat = ? AND stok >= ?")) {

            ps.setInt(1, item.getJumlah());
            ps.setString(2, item.getKodeObat());
            ps.setInt(3, item.getJumlah());

            if (ps.executeUpdate() == 0) {
                throw new TransaksiException(
                    "Stok " + item.getNamaObat() + " tidak cukup.");
            }
        }
    }

    public List<Transaksi> riwayat() throws TransaksiException {
        List<Transaksi> hasil = new ArrayList<>();

        try (Connection con = koneksiDB.getCon();
             PreparedStatement ps = con.prepareStatement(
                "SELECT t.id, t.tanggal, t.id_kasir, t.total, t.metode, t.bayar, t.kembalian, u.nama_lengkap "
                + "FROM transaksi t LEFT JOIN users u ON u.id = t.id_kasir "
                + "ORDER BY t.tanggal DESC, t.id DESC");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                hasil.add(bacaHeader(rs));
            }

        } catch (Exception e) {
            throw new TransaksiException(
                "Gagal mengambil riwayat transaksi: " + e.getMessage(), e);
        }

        return hasil;
    }

    public List<ItemKeranjang> ambilDetail(int idTransaksi)
            throws TransaksiException {

        List<ItemKeranjang> hasil = new ArrayList<>();

        try (Connection con = koneksiDB.getCon();
             PreparedStatement ps = con.prepareStatement(
                "SELECT d.id, d.kode_obat, o.nama_obat, "
                + "d.harga_satuan, d.jumlah "
                + "FROM detail_transaksi d "
                + "LEFT JOIN obat o ON o.kode_obat = d.kode_obat "
                + "WHERE d.id_transaksi = ? ORDER BY d.id")) {

            ps.setInt(1, idTransaksi);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String nama = rs.getString("nama_obat");
                    String kode = rs.getString("kode_obat");

                    ItemKeranjang item = new ItemKeranjang(
                        kode,
                        nama == null ? kode : nama,
                        rs.getDouble("harga_satuan"),
                        rs.getInt("jumlah"));

                    item.setIdDetail(rs.getInt("id"));
                    hasil.add(item);
                }
            }

        } catch (Exception e) {
            throw new TransaksiException(
                "Gagal mengambil detail transaksi: " + e.getMessage(), e);
        }

        return hasil;
    }

    public void ambilDetail(Transaksi t) throws TransaksiException {
        t.kosongkan();
        for (ItemKeranjang item : ambilDetail(t.getId())) {
            t.tambahItem(item);
        }
    }
    
    public Transaksi ambilTransaksi(int idTransaksi)
            throws TransaksiException {

        Transaksi t = null;

        try (Connection con = koneksiDB.getCon();
             PreparedStatement ps = con.prepareStatement(
                "SELECT t.id, t.tanggal, t.id_kasir, t.total, t.metode, t.bayar, t.kembalian, u.nama_lengkap "
                + "FROM transaksi t LEFT JOIN users u ON u.id = t.id_kasir "
                + "WHERE t.id = ?")) {

            ps.setInt(1, idTransaksi);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    t = bacaHeader(rs);
                }
            }

        } catch (Exception e) {
            throw new TransaksiException(
                "Gagal mengambil transaksi: " + e.getMessage(), e);
        }

        if (t != null) {
            for (ItemKeranjang item : ambilDetail(idTransaksi)) {
                t.tambahItem(item);
            }
        }

        return t;
    }

    private Transaksi bacaHeader(ResultSet rs) throws SQLException {
        Transaksi t = new Transaksi();

        t.setId(rs.getInt("id"));

        Timestamp waktu = rs.getTimestamp("tanggal");
        if (waktu != null) {
            t.setTanggal(waktu.toLocalDateTime());
        }

        t.setIdKasir(rs.getInt("id_kasir"));
        t.setNamaKasir(rs.getString("nama_lengkap"));
        t.setTotal(rs.getDouble("total"));
        t.setMetode(rs.getString("metode"));
        t.setBayar(rs.getDouble("bayar"));
        t.setKembalian(rs.getDouble("kembalian"));

        return t;
    }

    private LocalDate keLocalDate(Date d) {
        return d == null ? null : d.toLocalDate();
    }

    private void batalkan(Connection con) {
        if (con != null) {
            try {
                con.rollback();
            } catch (SQLException e) {
                System.out.println(
                    "Tidak ada yang bisa dibatalkan lagi: " + e.getMessage());
            }
        }
    }

    private void tutup(Connection con) {
        if (con != null) {
            try {
                con.close();
            } catch (SQLException e) {
                System.out.println(
                    "Gagal menutup koneksi: " + e.getMessage());
            }
        }
    }
}
