package Controler;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class koneksiDB {
    public static Connection con;
    public static Statement stm;
    
    public void config(){
        try {
            String url = "jdbc:mysql://127.0.0.1/apotekdb";
            String user = "root";
            String pass = "";
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            con = DriverManager.getConnection(url,user,pass);
            
            stm = (Statement)con.createStatement();
            System.out.println("Koneksi berhasil...");
        } catch (Exception e) {
            System.out.println("Koneksi gagal...");
            System.out.println(e.getMessage());
        }
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        koneksiDB kn = new koneksiDB();
        kn.config();
    }    
}
