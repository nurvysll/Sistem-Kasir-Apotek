package View;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JTable;

public class Tema {
    public static final Color PRIMARY = new Color(15, 76, 76);
    public static final Color SECONDARY = new Color(240, 245, 245);
    public static final Font FONT_JUDUL = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font FONT_BIASA = new Font("Segoe UI", Font.PLAIN, 13);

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