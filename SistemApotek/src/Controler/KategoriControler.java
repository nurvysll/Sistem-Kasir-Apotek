package Controler;

import Model.Kategori;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class KategoriControler {
    public KategoriControler() {
        koneksiDB.pastikan();
    }

    public ArrayList<Kategori> tampil() {
        ArrayList<Kategori> daftar = new ArrayList<>();
        try {
            PreparedStatement ps = koneksiDB.con.prepareStatement(
                "SELECT id, nama_kategori FROM kategori ORDER BY nama_kategori");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                daftar.add(new Kategori(rs.getInt("id"), rs.getString("nama_kategori")));
            }
        } catch (Exception e) {
            System.out.println("Gagal membaca kategori: " + e.getMessage());
        }
        return daftar;
    }

    public boolean tambah(Kategori k) {
        try {
            PreparedStatement ps = koneksiDB.con.prepareStatement(
                "INSERT INTO kategori (nama_kategori) VALUES (?)");
            ps.setString(1, k.getNamaKategori());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Gagal menambah kategori: " + e.getMessage());
            return false;
        }
    }

    public boolean ubah(Kategori k) {
        try {
            PreparedStatement ps = koneksiDB.con.prepareStatement(
                "UPDATE kategori SET nama_kategori=? WHERE id=?");
            ps.setString(1, k.getNamaKategori());
            ps.setInt(2, k.getId());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Gagal mengubah kategori: " + e.getMessage());
            return false;
        }
    }

    public boolean hapus(int id) {
        try {
            PreparedStatement ps = koneksiDB.con.prepareStatement(
                "DELETE FROM kategori WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Gagal menghapus kategori: " + e.getMessage());
            return false;
        }
    }
}