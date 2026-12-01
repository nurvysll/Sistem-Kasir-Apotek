package Controler;

import Model.Supplier;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class SupplierControler {
    public SupplierControler() {
        koneksiDB.pastikan();
    }

    public ArrayList<Supplier> tampil() {
        ArrayList<Supplier> daftar = new ArrayList<>();
        try {
            PreparedStatement ps = koneksiDB.con.prepareStatement(
                "SELECT id, nama, telepon, alamat FROM supplier ORDER BY nama");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                daftar.add(new Supplier(rs.getInt("id"), rs.getString("nama"),
                        rs.getString("telepon"), rs.getString("alamat")));
            }
        } catch (Exception e) {
            System.out.println("Gagal membaca supplier: " + e.getMessage());
        }
        return daftar;
    }

    public boolean tambah(Supplier s) {
        try {
            PreparedStatement ps = koneksiDB.con.prepareStatement(
                "INSERT INTO supplier (nama, telepon, alamat) VALUES (?,?,?)");
            ps.setString(1, s.getNama());
            ps.setString(2, s.getTelepon());
            ps.setString(3, s.getAlamat());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Gagal menambah supplier: " + e.getMessage());
            return false;
        }
    }

    public boolean ubah(Supplier s) {
        try {
            PreparedStatement ps = koneksiDB.con.prepareStatement(
                "UPDATE supplier SET nama=?, telepon=?, alamat=? WHERE id=?");
            ps.setString(1, s.getNama());
            ps.setString(2, s.getTelepon());
            ps.setString(3, s.getAlamat());
            ps.setInt(4, s.getId());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Gagal mengubah supplier: " + e.getMessage());
            return false;
        }
    }

    public boolean hapus(int id) {
        try {
            PreparedStatement ps = koneksiDB.con.prepareStatement(
                "DELETE FROM supplier WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Gagal menghapus supplier: " + e.getMessage());
            return false;
        }
    }
}