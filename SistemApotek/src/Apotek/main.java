package Apotek;

import Controler.koneksiDB;
import View.FormLogin;
import javax.swing.JOptionPane;

public class main {
    public static void main(String[] args) {
        koneksiDB db = new koneksiDB();
        db.config();

        if (koneksiDB.con == null) {
            JOptionPane.showMessageDialog(null, 
                    "Gagal terhubung ke database apotekdb!\nPastikan MySQL di XAMPP sudah aktif.", 
                    "Koneksi Error", 
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        java.awt.EventQueue.invokeLater(() -> {
            new FormLogin().setVisible(true);
        });
    }
}