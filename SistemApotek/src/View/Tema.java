package View;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JTable;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.WindowConstants;

public class Tema {
    public static final Color PRIMARY = new Color(15, 76, 76);
    public static final Color SECONDARY = new Color(240, 245, 245);
    public static final Font FONT_JUDUL = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font FONT_BIASA = new Font("Segoe UI", Font.PLAIN, 13);

    public static final DateTimeFormatter TGL_JAM = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
    
    public static String rp(double nilai) {
        return "Rp " + String.format(Locale.forLanguageTag("id-ID"), "%,.0f", nilai);
    }
    
    public static void siapkanJendela(JFrame f, String judul, int lebar, int tinggi) {
        f.setTitle(judul);
        f.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        f.setSize(lebar, tinggi);
        f.setLocationRelativeTo(null);
    }
    
    public static void gayaScroll(JScrollPane sp, JTable tbl) {
        styleTabel(tbl);
        tbl.setRowHeight(26);
        sp.setBorder(BorderFactory.createLineBorder(new Color(210, 220, 220)));
        sp.getViewport().setBackground(Color.WHITE);
    }
    
    public static void gayaInput(JTextField tf) {
        tf.setFont(FONT_BIASA);
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(190, 205, 205)),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)));
    }
    
    public static void gayaTombol(JButton btn, Color warna) {
        btn.setBackground(warna == null ? PRIMARY : warna);
        btn.setForeground(Color.WHITE);
        btn.setFont(FONT_BIASA);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
    }
    
    public static void styleTombol(JButton btn) {
        btn.setBackground(PRIMARY);
        btn.setForeground(Color.WHITE);
        btn.setFont(FONT_BIASA);
    }

    public static void styleTabel(JTable tbl) {
        tbl.setFont(FONT_BIASA);
        tbl.getTableHeader().setBackground(PRIMARY);
        tbl.getTableHeader().setForeground(Color.WHITE);
    }
}