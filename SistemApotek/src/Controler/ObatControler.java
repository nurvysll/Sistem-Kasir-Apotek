package Controler;
import Model.Obat;
import java.sql.*;
import java.util.*;

public class ObatControler {
    public ObatControler(){
        new koneksiDB().config();
    }
    
    public ArrayList<Obat> tampil(){
        ArrayList<Obat> daftar = new ArrayList<>();
        try {
            PreparedStatement ps = koneksiDB.con.prepareStatement("SELECT * FROM obat ORDER BY nama_obat");
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                Obat o = new Obat();
                o.setKodeObat(rs.getString("kode_obat"));
                o.setNamaObat(rs.getString("nama_obat"));
                o.setIdKategori(rs.getInt("id_kategori"));
                o.setIdSupplier(rs.getInt("id_supplier"));
                o.setHarga(rs.getDouble("harga"));
                o.setStok(rs.getInt("stok"));
                o.setKadaluarsa(rs.getDate("kadaluarsa").toLocalDate());
                daftar.add(o);
            }
        } catch (Exception e) {
            System.out.println("Gagal menemukan obat: " + e.getMessage());
        }
        return daftar;
    }
    
    public boolean tambah (Obat o) {
        try {
            PreparedStatement ps = koneksiDB.con.prepareStatement("INSERT INTO obat (kode_obat, nama_obat, id_kategori, id_supplier, harga, stok, kadaluarsa)" + "VALUES (?,?,?,?,?,?,?)");
            ps.setString(1, o.getKodeObat());
            ps.setString(2, o.getNamaObat());
            ps.setInt(3, o.getIdKategori());
            ps.setInt(4, o.getIdSupplier());
            ps.setDouble(5, o.getHarga());
            ps.setInt(6, o.getStok());
            ps.setDate(7, java.sql.Date.valueOf(o.getKadaluarsa()));
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Gagal menambah obat: " + e.getMessage());
            return false;
        }
    }
    
    public boolean ubah(Obat o) {
        try {
            PreparedStatement ps = koneksiDB.con.prepareStatement(
                "UPDATE obat SET nama_obat=?, id_kategori=?, id_supplier=?, harga=?, stok=?, kadalu arsa=? "
                + "WHERE kode_obat=?");
            ps.setString(1, o.getNamaObat());
            ps.setInt(2, o.getIdKategori());
            ps.setInt(3, o.getIdSupplier());
            ps.setDouble(4, o.getHarga());
            ps.setInt(5, o.getStok());
            ps.setDate(6, java.sql.Date.valueOf(o.getKadaluarsa()));
            ps.setString(7, o.getKodeObat());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Gagal mengubah obat: " + e.getMessage());
            return false;
        }
    }
    
    public boolean hapus(String kodeObat) {
        try {
            PreparedStatement ps = koneksiDB.con.prepareStatement(
                "DELETE FROM obat WHERE kode_obat=?");
            ps.setString(1, kodeObat);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Gagal menghapus obat: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<Obat> cari(String kata) {
        ArrayList<Obat> daftar = new ArrayList<>();
        try {
            PreparedStatement ps = koneksiDB.con.prepareStatement(
                "SELECT * FROM obat WHERE nama_obat LIKE ? OR kode_obat LIKE ?");
            ps.setString(1, "%" + kata + "%");
            ps.setString(2, "%" + kata + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Obat o = new Obat();
                o.setKodeObat(rs.getString("kode_obat"));
                o.setNamaObat(rs.getString("nama_obat"));
                o.setIdKategori(rs.getInt("id_kategori"));
                o.setIdSupplier(rs.getInt("id_supplier"));
                o.setHarga(rs.getDouble("harga"));
                o.setStok(rs.getInt("stok"));
                o.setKadaluarsa(rs.getDate("kadaluarsa").toLocalDate());
                daftar.add(o);
            }
        } catch (Exception e) {
            System.out.println("Gagal mencari obat: " + e.getMessage());
        }
        return daftar;
    }    
}
