package Controler;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LaporanControler {
    public LaporanControler() {
        koneksiDB.pastikan();
    }

    // Query yang hasilnya satu angka
    private double skalar(String sql, Object... param) {
        try {
            PreparedStatement ps = koneksiDB.con.prepareStatement(sql);
            for (int i = 0; i < param.length; i++) {
                ps.setObject(i + 1, param[i]);
            }
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble(1);
            }
        } catch (Exception e) {
            System.out.println("Gagal membuat laporan: " + e.getMessage());
        }
        return 0;
    }

    // ----- Untuk dashboard -----
    public double penjualanHariIni() {
        return skalar("SELECT COALESCE(SUM(total),0) FROM transaksi WHERE DATE(tanggal)=CURDATE()");
    }

    public int transaksiHariIni() {
        return (int) skalar("SELECT COUNT(*) FROM transaksi WHERE DATE(tanggal)=CURDATE()");
    }

    public int stokMenipis(int batas) {
        return (int) skalar("SELECT COUNT(*) FROM obat WHERE stok < ?", batas);
    }

    public int obatKadaluarsa() {
        return (int) skalar("SELECT COUNT(*) FROM obat WHERE kadaluarsa < CURDATE()");
    }

    // ----- Laporan penjualan per periode -----
    public double totalPenjualan(LocalDate dari, LocalDate sampai) {
        return skalar("SELECT COALESCE(SUM(total),0) FROM transaksi WHERE DATE(tanggal) BETWEEN ? AND ?",
            Date.valueOf(dari), Date.valueOf(sampai));
    }

    public int jumlahTransaksi(LocalDate dari, LocalDate sampai) {
        return (int) skalar("SELECT COUNT(*) FROM transaksi WHERE DATE(tanggal) BETWEEN ? AND ?",
            Date.valueOf(dari), Date.valueOf(sampai));
    }

    public double totalRetur(LocalDate dari, LocalDate sampai) {
        return skalar("SELECT COALESCE(SUM(nilai_retur),0) FROM retur WHERE DATE(tanggal) BETWEEN ? AND ?",
            Date.valueOf(dari), Date.valueOf(sampai));
    }

    /** Baris: id, tanggal, kasir, metode, total */
    public List<Object[]> penjualan(LocalDate dari, LocalDate sampai) {
        List<Object[]> hasil = new ArrayList<>();
        try {
            PreparedStatement ps = koneksiDB.con.prepareStatement(
                "SELECT t.id_transaksi, t.tanggal, u.nama_lengkap, t.metode, t.total FROM transaksi t "
                + "LEFT JOIN users u ON t.id_user = u.id_user WHERE DATE(t.tanggal) BETWEEN ? AND ? "
                + "ORDER BY t.tanggal DESC");
            ps.setDate(1, Date.valueOf(dari));
            ps.setDate(2, Date.valueOf(sampai));
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                hasil.add(new Object[] {rs.getInt(1), rs.getTimestamp(2).toLocalDateTime(), rs.getString(3),
                    rs.getString(4), rs.getDouble(5)});
            }
        } catch (Exception e) {
            System.out.println("Gagal membuat laporan penjualan: " + e.getMessage());
        }
        return hasil;
    }

    /** Baris: nama obat, jumlah terjual, total penjualan (10 teratas) */
    public List<Object[]> obatTerlaris(LocalDate dari, LocalDate sampai) {
        List<Object[]> hasil = new ArrayList<>();
        try {
            PreparedStatement ps = koneksiDB.con.prepareStatement(
                "SELECT o.nama_obat, SUM(d.jumlah) AS qty, SUM(d.subtotal) AS nilai FROM detail_transaksi d "
                + "JOIN transaksi t ON d.id_transaksi = t.id_transaksi "
                + "JOIN obat o ON d.kode_obat = o.kode_obat WHERE DATE(t.tanggal) BETWEEN ? AND ? "
                + "GROUP BY d.kode_obat, o.nama_obat ORDER BY qty DESC LIMIT 10");
            ps.setDate(1, Date.valueOf(dari));
            ps.setDate(2, Date.valueOf(sampai));
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                hasil.add(new Object[] {rs.getString(1), rs.getInt(2), rs.getDouble(3)});
            }
        } catch (Exception e) {
            System.out.println("Gagal membuat laporan obat terlaris: " + e.getMessage());
        }
        return hasil;
    }
}
