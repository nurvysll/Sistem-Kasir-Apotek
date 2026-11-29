package View;

import Controler.LaporanControler;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FormLaporan extends javax.swing.JFrame {


    private final LaporanControler ctrl = new LaporanControler();
    private DefaultTableModel modelJual;
    private DefaultTableModel modelLaris;

    public FormLaporan() {
        initComponents();
        Tema.siapkanJendela(this, "Laporan Penjualan", 1050, 700);
        Tema.gayaScroll(scrJual, tblJual);
        Tema.gayaScroll(scrLaris, tblLaris);
        Tema.gayaInput(txtDari);
        Tema.gayaInput(txtSampai);
        Tema.gayaTombol(btnTampil, btnTampil.getBackground());
        modelJual = (DefaultTableModel) tblJual.getModel();
        modelLaris = (DefaultTableModel) tblLaris.getModel();

        // Periode awal: tanggal 1 bulan ini sampai hari ini
        LocalDate hariIni = LocalDate.now();
        txtDari.setText(hariIni.withDayOfMonth(1).toString());
        txtSampai.setText(hariIni.toString());
        tampilkan();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        lblJudul = new javax.swing.JLabel();
        lblSub = new javax.swing.JLabel();
        pnlIsi = new javax.swing.JPanel();
        pnlAtas = new javax.swing.JPanel();
        pnlFilter = new javax.swing.JPanel();
        lblDari = new javax.swing.JLabel();
        txtDari = new javax.swing.JTextField();
        lblSampai = new javax.swing.JLabel();
        txtSampai = new javax.swing.JTextField();
        btnTampil = new javax.swing.JButton();
        pnlRingkas = new javax.swing.JPanel();
        pnlPenjualan = new javax.swing.JPanel();
        pnlGarisPenjualan = new javax.swing.JPanel();
        pnlIsiPenjualan = new javax.swing.JPanel();
        lblJudulPenjualan = new javax.swing.JLabel();
        lblPenjualan = new javax.swing.JLabel();
        pnlJumlah = new javax.swing.JPanel();
        pnlGarisJumlah = new javax.swing.JPanel();
        pnlIsiJumlah = new javax.swing.JPanel();
        lblJudulJumlah = new javax.swing.JLabel();
        lblJumlah = new javax.swing.JLabel();
        pnlRetur = new javax.swing.JPanel();
        pnlGarisRetur = new javax.swing.JPanel();
        pnlIsiRetur = new javax.swing.JPanel();
        lblJudulRetur = new javax.swing.JLabel();
        lblRetur = new javax.swing.JLabel();
        pnlBersih = new javax.swing.JPanel();
        pnlGarisBersih = new javax.swing.JPanel();
        pnlIsiBersih = new javax.swing.JPanel();
        lblJudulBersih = new javax.swing.JLabel();
        lblBersih = new javax.swing.JLabel();
        pnlTabel = new javax.swing.JPanel();
        pnlKiri = new javax.swing.JPanel();
        lblJual = new javax.swing.JLabel();
        scrJual = new javax.swing.JScrollPane();
        tblJual = new javax.swing.JTable();
        pnlKanan = new javax.swing.JPanel();
        lblLaris = new javax.swing.JLabel();
        scrLaris = new javax.swing.JScrollPane();
        tblLaris = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Laporan Penjualan");

        pnlHeader.setBackground(new java.awt.Color(19, 78, 74));
        pnlHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 24, 14, 24));
        pnlHeader.setLayout(new java.awt.GridLayout(0, 1));

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblJudul.setForeground(new java.awt.Color(255, 255, 255));
        lblJudul.setText("Laporan Penjualan Obat");
        pnlHeader.add(lblJudul);

        lblSub.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSub.setForeground(new java.awt.Color(204, 251, 241));
        lblSub.setText("Pilih periode, lalu tekan Tampilkan");
        pnlHeader.add(lblSub);

        getContentPane().add(pnlHeader, java.awt.BorderLayout.NORTH);

        pnlIsi.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 20, 16, 20));
        pnlIsi.setOpaque(false);
        pnlIsi.setLayout(new java.awt.BorderLayout(0, 14));

        pnlAtas.setOpaque(false);
        pnlAtas.setLayout(new java.awt.BorderLayout(0, 12));

        pnlFilter.setOpaque(false);
        pnlFilter.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 0));

        lblDari.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblDari.setForeground(new java.awt.Color(19, 78, 74));
        lblDari.setText("Dari (yyyy-mm-dd)");
        pnlFilter.add(lblDari);

        txtDari.setPreferredSize(new java.awt.Dimension(130, 36));
        pnlFilter.add(txtDari);

        lblSampai.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblSampai.setForeground(new java.awt.Color(19, 78, 74));
        lblSampai.setText("Sampai");
        pnlFilter.add(lblSampai);

        txtSampai.setPreferredSize(new java.awt.Dimension(130, 36));
        pnlFilter.add(txtSampai);

        btnTampil.setBackground(new java.awt.Color(15, 118, 110));
        btnTampil.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnTampil.setForeground(new java.awt.Color(255, 255, 255));
        btnTampil.setText("Tampilkan");
        btnTampil.addActionListener(this::btnTampilActionPerformed);
        pnlFilter.add(btnTampil);

        pnlAtas.add(pnlFilter, java.awt.BorderLayout.NORTH);

        pnlRingkas.setOpaque(false);
        pnlRingkas.setLayout(new java.awt.GridLayout(1, 4, 12, 0));

        pnlPenjualan.setBackground(new java.awt.Color(255, 255, 255));
        pnlPenjualan.setLayout(new java.awt.BorderLayout());

        pnlGarisPenjualan.setBackground(new java.awt.Color(15, 118, 110));
        pnlGarisPenjualan.setPreferredSize(new java.awt.Dimension(8, 10));
        pnlPenjualan.add(pnlGarisPenjualan, java.awt.BorderLayout.WEST);

        pnlIsiPenjualan.setOpaque(false);
        pnlIsiPenjualan.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 20, 12, 12));
        pnlIsiPenjualan.setLayout(new java.awt.GridLayout(0, 1));

        lblJudulPenjualan.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblJudulPenjualan.setForeground(new java.awt.Color(107, 114, 128));
        lblJudulPenjualan.setText("Total Penjualan");
        pnlIsiPenjualan.add(lblJudulPenjualan);

        lblPenjualan.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblPenjualan.setForeground(new java.awt.Color(15, 118, 110));
        lblPenjualan.setText("-");
        pnlIsiPenjualan.add(lblPenjualan);

        pnlPenjualan.add(pnlIsiPenjualan, java.awt.BorderLayout.CENTER);

        pnlRingkas.add(pnlPenjualan);

        pnlJumlah.setBackground(new java.awt.Color(255, 255, 255));
        pnlJumlah.setLayout(new java.awt.BorderLayout());

        pnlGarisJumlah.setBackground(new java.awt.Color(37, 99, 235));
        pnlGarisJumlah.setPreferredSize(new java.awt.Dimension(8, 10));
        pnlJumlah.add(pnlGarisJumlah, java.awt.BorderLayout.WEST);

        pnlIsiJumlah.setOpaque(false);
        pnlIsiJumlah.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 20, 12, 12));
        pnlIsiJumlah.setLayout(new java.awt.GridLayout(0, 1));

        lblJudulJumlah.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblJudulJumlah.setForeground(new java.awt.Color(107, 114, 128));
        lblJudulJumlah.setText("Jumlah Transaksi");
        pnlIsiJumlah.add(lblJudulJumlah);

        lblJumlah.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblJumlah.setForeground(new java.awt.Color(37, 99, 235));
        lblJumlah.setText("-");
        pnlIsiJumlah.add(lblJumlah);

        pnlJumlah.add(pnlIsiJumlah, java.awt.BorderLayout.CENTER);

        pnlRingkas.add(pnlJumlah);

        pnlRetur.setBackground(new java.awt.Color(255, 255, 255));
        pnlRetur.setLayout(new java.awt.BorderLayout());

        pnlGarisRetur.setBackground(new java.awt.Color(245, 158, 11));
        pnlGarisRetur.setPreferredSize(new java.awt.Dimension(8, 10));
        pnlRetur.add(pnlGarisRetur, java.awt.BorderLayout.WEST);

        pnlIsiRetur.setOpaque(false);
        pnlIsiRetur.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 20, 12, 12));
        pnlIsiRetur.setLayout(new java.awt.GridLayout(0, 1));

        lblJudulRetur.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblJudulRetur.setForeground(new java.awt.Color(107, 114, 128));
        lblJudulRetur.setText("Total Retur");
        pnlIsiRetur.add(lblJudulRetur);

        lblRetur.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblRetur.setForeground(new java.awt.Color(245, 158, 11));
        lblRetur.setText("-");
        pnlIsiRetur.add(lblRetur);

        pnlRetur.add(pnlIsiRetur, java.awt.BorderLayout.CENTER);

        pnlRingkas.add(pnlRetur);

        pnlBersih.setBackground(new java.awt.Color(255, 255, 255));
        pnlBersih.setLayout(new java.awt.BorderLayout());

        pnlGarisBersih.setBackground(new java.awt.Color(19, 78, 74));
        pnlGarisBersih.setPreferredSize(new java.awt.Dimension(8, 10));
        pnlBersih.add(pnlGarisBersih, java.awt.BorderLayout.WEST);

        pnlIsiBersih.setOpaque(false);
        pnlIsiBersih.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 20, 12, 12));
        pnlIsiBersih.setLayout(new java.awt.GridLayout(0, 1));

        lblJudulBersih.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblJudulBersih.setForeground(new java.awt.Color(107, 114, 128));
        lblJudulBersih.setText("Pendapatan Bersih");
        pnlIsiBersih.add(lblJudulBersih);

        lblBersih.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblBersih.setForeground(new java.awt.Color(19, 78, 74));
        lblBersih.setText("-");
        pnlIsiBersih.add(lblBersih);

        pnlBersih.add(pnlIsiBersih, java.awt.BorderLayout.CENTER);

        pnlRingkas.add(pnlBersih);

        pnlAtas.add(pnlRingkas, java.awt.BorderLayout.CENTER);

        pnlIsi.add(pnlAtas, java.awt.BorderLayout.NORTH);

        pnlTabel.setOpaque(false);
        pnlTabel.setLayout(new java.awt.GridLayout(1, 2, 14, 0));

        pnlKiri.setOpaque(false);
        pnlKiri.setLayout(new java.awt.BorderLayout(0, 6));

        lblJual.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblJual.setForeground(new java.awt.Color(19, 78, 74));
        lblJual.setText("Daftar Transaksi");
        pnlKiri.add(lblJual, java.awt.BorderLayout.NORTH);

        tblJual.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Tanggal", "Kasir", "Metode", "Total"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrJual.setViewportView(tblJual);

        pnlKiri.add(scrJual, java.awt.BorderLayout.CENTER);

        pnlTabel.add(pnlKiri);

        pnlKanan.setOpaque(false);
        pnlKanan.setLayout(new java.awt.BorderLayout(0, 6));

        lblLaris.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblLaris.setForeground(new java.awt.Color(19, 78, 74));
        lblLaris.setText("10 Obat Terlaris");
        pnlKanan.add(lblLaris, java.awt.BorderLayout.NORTH);

        tblLaris.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Obat", "Terjual", "Nilai"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrLaris.setViewportView(tblLaris);

        pnlKanan.add(scrLaris, java.awt.BorderLayout.CENTER);

        pnlTabel.add(pnlKanan);

        pnlIsi.add(pnlTabel, java.awt.BorderLayout.CENTER);

        getContentPane().add(pnlIsi, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTampilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTampilActionPerformed
        tampilkan();
    }//GEN-LAST:event_btnTampilActionPerformed

    private void tampilkan() {
        LocalDate dari;
        LocalDate sampai;
        try {
            dari = LocalDate.parse(txtDari.getText().trim());
            sampai = LocalDate.parse(txtSampai.getText().trim());
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Format tanggal harus yyyy-mm-dd (contoh 2026-11-29)");
            return;
        }
        if (sampai.isBefore(dari)) {
            JOptionPane.showMessageDialog(this, "Tanggal akhir tidak boleh sebelum tanggal awal");
            return;
        }
        double jual = ctrl.totalPenjualan(dari, sampai);
        double retur = ctrl.totalRetur(dari, sampai);
        lblPenjualan.setText(Tema.rp(jual));
        lblJumlah.setText(String.valueOf(ctrl.jumlahTransaksi(dari, sampai)));
        lblRetur.setText(Tema.rp(retur));
        lblBersih.setText(Tema.rp(jual - retur));

        modelJual.setRowCount(0);
        for (Object[] r : ctrl.penjualan(dari, sampai)) {
            modelJual.addRow(new Object[] {r[0], ((LocalDateTime) r[1]).format(Tema.TGL_JAM), r[2], r[3],
                Tema.rp((double) r[4])});
        }
        modelLaris.setRowCount(0);
        for (Object[] r : ctrl.obatTerlaris(dari, sampai)) {
            modelLaris.addRow(new Object[] {r[0], r[1], Tema.rp((double) r[2])});
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnTampil;
    private javax.swing.JLabel lblBersih;
    private javax.swing.JLabel lblDari;
    private javax.swing.JLabel lblJual;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblJudulBersih;
    private javax.swing.JLabel lblJudulJumlah;
    private javax.swing.JLabel lblJudulPenjualan;
    private javax.swing.JLabel lblJudulRetur;
    private javax.swing.JLabel lblJumlah;
    private javax.swing.JLabel lblLaris;
    private javax.swing.JLabel lblPenjualan;
    private javax.swing.JLabel lblRetur;
    private javax.swing.JLabel lblSampai;
    private javax.swing.JLabel lblSub;
    private javax.swing.JPanel pnlAtas;
    private javax.swing.JPanel pnlBersih;
    private javax.swing.JPanel pnlFilter;
    private javax.swing.JPanel pnlGarisBersih;
    private javax.swing.JPanel pnlGarisJumlah;
    private javax.swing.JPanel pnlGarisPenjualan;
    private javax.swing.JPanel pnlGarisRetur;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlIsi;
    private javax.swing.JPanel pnlIsiBersih;
    private javax.swing.JPanel pnlIsiJumlah;
    private javax.swing.JPanel pnlIsiPenjualan;
    private javax.swing.JPanel pnlIsiRetur;
    private javax.swing.JPanel pnlJumlah;
    private javax.swing.JPanel pnlKanan;
    private javax.swing.JPanel pnlKiri;
    private javax.swing.JPanel pnlPenjualan;
    private javax.swing.JPanel pnlRetur;
    private javax.swing.JPanel pnlRingkas;
    private javax.swing.JPanel pnlTabel;
    private javax.swing.JScrollPane scrJual;
    private javax.swing.JScrollPane scrLaris;
    private javax.swing.JTable tblJual;
    private javax.swing.JTable tblLaris;
    private javax.swing.JTextField txtDari;
    private javax.swing.JTextField txtSampai;
    // End of variables declaration//GEN-END:variables
}
