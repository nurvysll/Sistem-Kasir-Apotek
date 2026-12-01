package Controler;

import Model.ItemKeranjang;
import Model.Retur;
import java.sql.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

public class ReturControler {
    public ReturControler() {
        koneksiDB.pastikan();
    }

    /** Item pada sebuah transaksi beserta jumlah yang sudah diretur. Kosong kalau transaksi tidak ada. */
    public ArrayList<ItemKeranjang> itemUntukRetur(int idTransaksi) {
        Map<String, ItemKeranjang> peta = new LinkedHashMap<>();
        try {
            PreparedStatement ps = koneksiDB.con.prepareStatement(
                "SELECT d.kode_obat, o.nama_obat, SUM(d.jumlah) AS jml, SUM(d.subtotal) / SUM(d.jumlah) AS harga "
                + "FROM detail_transaksi d LEFT JOIN obat o ON d.kode_obat = o.kode_obat "
                + "WHERE d.id_transaksi=? GROUP BY d.kode_obat, o.nama_obat");
            ps.setInt(1, idTransaksi);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                peta.put(rs.getString("kode_obat"), new ItemKeranjang(rs.getString("kode_obat"),
                    rs.getString("nama_obat"), rs.getDouble("harga"), rs.getInt("jml")));
            }
            PreparedStatement ps2 = koneksiDB.con.prepareStatement(
                "SELECT d.kode_obat, SUM(r.jumlah) AS jml "
                + "FROM retur r JOIN detail_transaksi d ON r.id_detail_transaksi = d.id "
                + "WHERE d.id_transaksi=? GROUP BY d.kode_obat");
            ps2.setInt(1, idTransaksi);
            ResultSet rs2 = ps2.executeQuery();
            while (rs2.next()) {
                ItemKeranjang it = peta.get(rs2.getString("kode_obat"));
                if (it != null) {
                    it.setJumlahRetur(rs2.getInt("jml"));
                }
            }
        } catch (Exception e) {
            System.out.println("Gagal mengambil item retur: " + e.getMessage());
        }
        return new ArrayList<>(peta.values());
    }

    /**
     * Memproses retur. Hanya boleh untuk obat yang ada di transaksi tersebut
     * dan tidak boleh melebihi jumlah yang dibeli. Stok dikembalikan.
     */
    public void proses(Retur r) throws TransaksiException {
        Connection c = koneksiDB.pastikan();
        if (c == null) {
            throw new TransaksiException("Tidak terhubung ke database");
        }
        try {
            c.setAutoCommit(false);
            int dibeli = 0;
            double harga = 0;
            try (PreparedStatement ps = c.prepareStatement(
                    "SELECT SUM(jumlah) AS jml, SUM(subtotal) / SUM(jumlah) AS harga FROM detail_transaksi "
                    + "WHERE id_transaksi=? AND kode_obat=?")) {
                ps.setInt(1, r.getIdTransaksi());
                ps.setString(2, r.getKodeObat());
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        dibeli = rs.getInt("jml");
                        harga = rs.getDouble("harga");
                    }
                }
            }
            if (dibeli <= 0) {
                throw new TransaksiException("Obat tersebut tidak tercatat pada transaksi #" + r.getIdTransaksi());
            }
            int sudah = 0;
            try (PreparedStatement ps = c.prepareStatement(
                "SELECT COALESCE(SUM(r.jumlah),0) AS jml FROM retur r "
                + "JOIN detail_transaksi d ON r.id_detail_transaksi = d.id "
                + "WHERE d.id_transaksi=? AND d.kode_obat=?")) {
                ps.setInt(1, r.getIdTransaksi());
                ps.setString(2, r.getKodeObat());
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        sudah = rs.getInt("jml");
                    }
                }
            }
            int sisa = dibeli - sudah;
            if (r.getJumlah() <= 0) {
                throw new TransaksiException("Jumlah retur harus lebih dari 0");
            }
            if (r.getJumlah() > sisa) {
                throw new TransaksiException("Jumlah retur melebihi yang bisa diretur (sisa " + sisa + ")");
            }
            double nilai = harga * r.getJumlah();
            int idDetail = 0;
            try (PreparedStatement ps = c.prepareStatement(
                    "SELECT id FROM detail_transaksi WHERE id_transaksi=? AND kode_obat=? ORDER BY id LIMIT 1")) {
                ps.setInt(1, r.getIdTransaksi());
                ps.setString(2, r.getKodeObat());
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        idDetail = rs.getInt("id");
                    }
                }
            }
            try (PreparedStatement ps = c.prepareStatement(
                    "INSERT INTO retur (id_detail_transaksi, jumlah, alasan, tanggal, nilai_retur) "
                    + "VALUES (?,?,?,?,?)")) {
                ps.setInt(1, idDetail);
                ps.setInt(2, r.getJumlah());
                ps.setString(3, r.getAlasan());
                ps.setTimestamp(4, new java.sql.Timestamp(System.currentTimeMillis()));
                ps.setDouble(5, nilai);
                ps.executeUpdate();
            }
            try (PreparedStatement ps = c.prepareStatement("UPDATE obat SET stok = stok + ? WHERE kode_obat=?")) {
                ps.setInt(1, r.getJumlah());
                ps.setString(2, r.getKodeObat());
                ps.executeUpdate();
            }
            c.commit();
            r.setNilaiRetur(nilai);
        } catch (TransaksiException e) {
            rollback(c);
            throw e;
        } catch (Exception e) {
            rollback(c);
            throw new TransaksiException("Retur gagal: " + e.getMessage());
        } finally {
            try {
                c.setAutoCommit(true);
            } catch (SQLException ignored) {
            }
        }
    }

    private void rollback(Connection c) {
        try {
            c.rollback();
        } catch (SQLException ignored) {
        }
    }

    public ArrayList<Retur> riwayat(int idTransaksi) {
        ArrayList<Retur> daftar = new ArrayList<>();
        try {
            PreparedStatement ps = koneksiDB.con.prepareStatement(
                "SELECT r.*, o.nama_obat FROM retur r LEFT JOIN obat o ON r.kode_obat = o.kode_obat "
                + "WHERE r.id_transaksi=? ORDER BY r.tanggal DESC");
            ps.setInt(1, idTransaksi);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Retur r = new Retur();
                r.setIdRetur(rs.getInt("id_retur"));
                r.setIdTransaksi(rs.getInt("id_transaksi"));
                r.setKodeObat(rs.getString("kode_obat"));
                r.setNamaObat(rs.getString("nama_obat"));
                r.setJumlah(rs.getInt("jumlah"));
                r.setAlasan(rs.getString("alasan"));
                r.setTanggal(rs.getTimestamp("tanggal").toLocalDateTime());
                r.setNilaiRetur(rs.getDouble("nilai_retur"));
                daftar.add(r);
            }
        } catch (Exception e) {
            System.out.println("Gagal menampilkan riwayat retur: " + e.getMessage());
        }
        return daftar;
    }
}
