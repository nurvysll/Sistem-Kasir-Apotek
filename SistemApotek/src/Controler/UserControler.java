package Controler;

import Model.Admin;
import Model.Kasir;
import Model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserControler {

    public User login(String username, String password) {
        try {
            if (koneksiDB.con == null || koneksiDB.con.isClosed()) {
                koneksiDB db = new koneksiDB();
                db.config();
            }
            Connection conn = koneksiDB.con;

            String sql = "SELECT * FROM users WHERE username = ? AND (password = SHA2(?, 256) OR password = ?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, username);
            pst.setString(2, password);
            pst.setString(3, password);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                int id = rs.getInt("id");
                String uname = rs.getString("username");
                String nama = rs.getString("nama_lengkap");
                String role = rs.getString("role");

                User user;
                if (role.equalsIgnoreCase("ADMIN")) {
                    user = new Admin(id, uname, nama);
                } else {
                    user = new Kasir(id, uname, nama);
                }

                Sesi.setUser(user);
                return user;
            }
        } catch (Exception e) {
            System.out.println("Error Login: " + e.getMessage());
        }
        return null;
    }
}