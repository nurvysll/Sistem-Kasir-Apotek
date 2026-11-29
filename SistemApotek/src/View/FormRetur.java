package View;

import Controler.ReturControler;
import Controler.Sesi;
import Controler.TransaksiException;
import Model.ItemKeranjang;
import Model.Retur;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableModel;

public class FormRetur extends javax.swing.JFrame {


    private final ReturControler ctrl = new ReturControler();
    private ArrayList<ItemKeranjang> items = new ArrayList<>();
    private int idTransaksi = 0;
    private DefaultTableModel modelItem;
    private DefaultTableModel modelRetur;
    private SpinnerNumberModel modelJumlah;

    public FormRetur() {
        initComponents();
        Tema.siapkanJendela(this, "Retur Obat", 980, 700);
        Tema.gayaScroll(scrItem, tblItem);
        Tema.gayaScroll(scrRetur, tblRetur);
        Tema.gayaInput(txtId);
        Tema.gayaInput(txtAlasan);
        Tema.gayaTombol(btnCari, btnCari.getBackground());
        Tema.gayaTombol(btnProses, btnProses.getBackground());
        modelItem = (DefaultTableModel) tblItem.getModel();
        modelRetur = (DefaultTableModel) tblRetur.getModel();
        modelJumlah = (SpinnerNumberModel) spJumlah.getModel();

        // Pilih obat di tabel -> atur batas jumlah retur
        tblItem.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                aturJumlah();
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        lblJudul = new javax.swing.JLabel();
        lblSub = new javax.swing.JLabel();
        pnlIsi = new javax.swing.JPanel();
        pnlCari = new javax.swing.JPanel();
        lblNoTransaksi = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        pnlTengah = new javax.swing.JPanel();
        scrItem = new javax.swing.JScrollPane();
        tblItem = new javax.swing.JTable();
        pnlRiwayat = new javax.swing.JPanel();
        lblRiwayat = new javax.swing.JLabel();
        scrRetur = new javax.swing.JScrollPane();
        tblRetur = new javax.swing.JTable();
        pnlProses = new javax.swing.JPanel();
        pnlKiri = new javax.swing.JPanel();
        lblJumlah = new javax.swing.JLabel();
        spJumlah = new javax.swing.JSpinner();
        lblAlasan = new javax.swing.JLabel();
        txtAlasan = new javax.swing.JTextField();
        btnProses = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Retur Obat");

        pnlHeader.setBackground(new java.awt.Color(107, 144, 128));
        pnlHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 24, 14, 24));
        pnlHeader.setLayout(new java.awt.GridLayout(0, 1));

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblJudul.setForeground(new java.awt.Color(255, 255, 255));
        lblJudul.setText("Retur Obat");
        pnlHeader.add(lblJudul);

        lblSub.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSub.setForeground(new java.awt.Color(204, 251, 241));
        lblSub.setText("Masukkan nomor transaksi, lalu pilih obat yang dikembalikan");
        pnlHeader.add(lblSub);

        getContentPane().add(pnlHeader, java.awt.BorderLayout.NORTH);

        pnlIsi.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 20, 16, 20));
        pnlIsi.setOpaque(false);
        pnlIsi.setLayout(new java.awt.BorderLayout(0, 12));

        pnlCari.setOpaque(false);
        pnlCari.setLayout(new java.awt.BorderLayout(8, 0));

        lblNoTransaksi.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblNoTransaksi.setForeground(new java.awt.Color(19, 78, 74));
        lblNoTransaksi.setText("No. Transaksi");
        pnlCari.add(lblNoTransaksi, java.awt.BorderLayout.WEST);

        txtId.addActionListener(this::txtIdActionPerformed);
        pnlCari.add(txtId, java.awt.BorderLayout.CENTER);

        btnCari.setBackground(new java.awt.Color(244, 239, 226));
        btnCari.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnCari.setForeground(new java.awt.Color(19, 78, 74));
        btnCari.setText("Cari Transaksi");
        btnCari.addActionListener(this::btnCariActionPerformed);
        pnlCari.add(btnCari, java.awt.BorderLayout.EAST);

        pnlIsi.add(pnlCari, java.awt.BorderLayout.NORTH);

        pnlTengah.setOpaque(false);
        pnlTengah.setLayout(new java.awt.GridLayout(2, 1, 0, 10));

        tblItem.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Kode", "Obat", "Harga", "Dibeli", "Sudah Diretur", "Bisa Diretur"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrItem.setViewportView(tblItem);

        pnlTengah.add(scrItem);

        pnlRiwayat.setOpaque(false);
        pnlRiwayat.setLayout(new java.awt.BorderLayout(0, 6));

        lblRiwayat.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblRiwayat.setForeground(new java.awt.Color(19, 78, 74));
        lblRiwayat.setText("Riwayat retur transaksi ini");
        pnlRiwayat.add(lblRiwayat, java.awt.BorderLayout.NORTH);

        tblRetur.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID Retur", "Tanggal", "Obat", "Jumlah", "Nilai", "Alasan"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrRetur.setViewportView(tblRetur);

        pnlRiwayat.add(scrRetur, java.awt.BorderLayout.CENTER);

        pnlTengah.add(pnlRiwayat);

        pnlIsi.add(pnlTengah, java.awt.BorderLayout.CENTER);

        pnlProses.setOpaque(false);
        pnlProses.setLayout(new java.awt.BorderLayout(10, 0));

        pnlKiri.setOpaque(false);
        pnlKiri.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 0));

        lblJumlah.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblJumlah.setForeground(new java.awt.Color(19, 78, 74));
        lblJumlah.setText("Jumlah");
        pnlKiri.add(lblJumlah);

        spJumlah.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        spJumlah.setModel(new javax.swing.SpinnerNumberModel(1, 1, 1, 1));
        spJumlah.setPreferredSize(new java.awt.Dimension(80, 36));
        pnlKiri.add(spJumlah);

        lblAlasan.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblAlasan.setForeground(new java.awt.Color(19, 78, 74));
        lblAlasan.setText("Alasan");
        pnlKiri.add(lblAlasan);

        txtAlasan.setPreferredSize(new java.awt.Dimension(300, 36));
        pnlKiri.add(txtAlasan);

        pnlProses.add(pnlKiri, java.awt.BorderLayout.CENTER);

        btnProses.setBackground(new java.awt.Color(245, 158, 11));
        btnProses.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnProses.setForeground(new java.awt.Color(255, 255, 255));
        btnProses.setText("Proses Retur");
        btnProses.setEnabled(false);
        btnProses.addActionListener(this::btnProsesActionPerformed);
        pnlProses.add(btnProses, java.awt.BorderLayout.EAST);

        pnlIsi.add(pnlProses, java.awt.BorderLayout.SOUTH);

        getContentPane().add(pnlIsi, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdActionPerformed
        cariTransaksi();
    }//GEN-LAST:event_txtIdActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        cariTransaksi();
    }//GEN-LAST:event_btnCariActionPerformed

    private void btnProsesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProsesActionPerformed
        prosesRetur();
    }//GEN-LAST:event_btnProsesActionPerformed

    private void cariTransaksi() {
        try {
            idTransaksi = Integer.parseInt(txtId.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Nomor transaksi harus angka");
            return;
        }
        items = ctrl.itemUntukRetur(idTransaksi);
        if (items.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Transaksi #" + idTransaksi + " tidak ditemukan");
            modelItem.setRowCount(0);
            modelRetur.setRowCount(0);
            btnProses.setEnabled(false);
            return;
        }
        muatTabel();
    }

    private void muatTabel() {
        modelItem.setRowCount(0);
        for (ItemKeranjang i : items) {
            modelItem.addRow(new Object[] {i.getKodeObat(), i.getNamaObat(), Tema.rp(i.getHarga()),
                i.getJumlah(), i.getJumlahRetur(), i.getSisaRetur()});
        }
        modelRetur.setRowCount(0);
        for (Retur r : ctrl.riwayat(idTransaksi)) {
            modelRetur.addRow(new Object[] {r.getIdRetur(), r.getTanggal().format(Tema.TGL_JAM), r.getNamaObat(),
                r.getJumlah(), Tema.rp(r.getNilaiRetur()), r.getAlasan()});
        }
        aturJumlah();
    }

    private void aturJumlah() {
        int b = tblItem.getSelectedRow();
        if (b < 0 || b >= items.size() || items.get(b).getSisaRetur() <= 0) {
            btnProses.setEnabled(false);
            return;
        }
        modelJumlah.setMaximum(items.get(b).getSisaRetur());
        modelJumlah.setValue(1);
        btnProses.setEnabled(true);
    }

    private void prosesRetur() {
        int b = tblItem.getSelectedRow();
        if (b < 0 || b >= items.size()) {
            JOptionPane.showMessageDialog(this, "Pilih obat yang diretur dulu");
            return;
        }
        if (txtAlasan.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "Alasan retur wajib diisi");
            return;
        }
        ItemKeranjang it = items.get(b);
        Retur r = new Retur();
        r.setIdTransaksi(idTransaksi);
        r.setKodeObat(it.getKodeObat());
        r.setJumlah((int) spJumlah.getValue());
        r.setAlasan(txtAlasan.getText().trim());
        r.setIdUser(Sesi.getUser().getIdUser());
        if (JOptionPane.showConfirmDialog(this, "Retur " + r.getJumlah() + " x " + it.getNamaObat() + "?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            ctrl.proses(r);
            JOptionPane.showMessageDialog(this, "Retur berhasil. Nilai retur: " + Tema.rp(r.getNilaiRetur())
                + "\nStok obat sudah dikembalikan.");
            txtAlasan.setText("");
            items = ctrl.itemUntukRetur(idTransaksi);
            muatTabel();
        } catch (TransaksiException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Retur ditolak", JOptionPane.WARNING_MESSAGE);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnProses;
    private javax.swing.JLabel lblAlasan;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblJumlah;
    private javax.swing.JLabel lblNoTransaksi;
    private javax.swing.JLabel lblRiwayat;
    private javax.swing.JLabel lblSub;
    private javax.swing.JPanel pnlCari;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlIsi;
    private javax.swing.JPanel pnlKiri;
    private javax.swing.JPanel pnlProses;
    private javax.swing.JPanel pnlRiwayat;
    private javax.swing.JPanel pnlTengah;
    private javax.swing.JScrollPane scrItem;
    private javax.swing.JScrollPane scrRetur;
    private javax.swing.JSpinner spJumlah;
    private javax.swing.JTable tblItem;
    private javax.swing.JTable tblRetur;
    private javax.swing.JTextField txtAlasan;
    private javax.swing.JTextField txtId;
    // End of variables declaration//GEN-END:variables
}