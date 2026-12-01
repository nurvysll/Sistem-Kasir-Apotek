package View;

import Controler.Sesi;
import Controler.TransaksiControler;
import Controler.TransaksiException;
import Model.ItemKeranjang;
import Model.Pembayaran;
import Model.Transaksi;
import java.awt.Color;
import java.awt.Component;
import java.time.LocalDate;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class FormKasir extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormKasir.class.getName());

    private final TransaksiControler controler = new TransaksiControler();
    private Transaksi keranjang = new Transaksi();

    private final int idKasir;

    private static String rupiah(double nilai) {
        return "Rp " + String.format(new Locale("id", "ID"), "%,.0f", nilai);
    }

    private double bacaBayar() {
        String angka = txtBayar.getText().replaceAll("[^0-9]", "");
        if (angka.isEmpty()) {
            return 0;
        }
        try {
            return Double.parseDouble(angka);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private static class ObatRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable tabel, Object nilai, boolean dipilih,
                boolean fokus, int baris, int kolom) {
            if (kolom == 2 && nilai instanceof Number) {
                nilai = rupiah(((Number) nilai).doubleValue());
            }
            Component c = super.getTableCellRendererComponent(tabel, nilai, dipilih, fokus, baris, kolom);
            setHorizontalAlignment(kolom == 2 || kolom == 3 ? SwingConstants.RIGHT : SwingConstants.LEFT);

            Object stok = tabel.getValueAt(baris, 3);
            Object kdl = tabel.getValueAt(baris, 4);
            boolean habis = stok instanceof Number && ((Number) stok).intValue() <= 0;
            boolean expired = kdl instanceof LocalDate && ((LocalDate) kdl).isBefore(LocalDate.now());

            if (!dipilih) {
                c.setForeground(habis || expired ? Color.RED : tabel.getForeground());
            }
            return c;
        }
    }
    
    private static class RupiahRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable tabel, Object nilai, boolean dipilih,
                boolean fokus, int baris, int kolom) {
            if (nilai instanceof Number) {
                nilai = rupiah(((Number) nilai).doubleValue());
            }
            Component c = super.getTableCellRendererComponent(tabel, nilai, dipilih, fokus, baris, kolom);
            setHorizontalAlignment(SwingConstants.RIGHT);
            return c;
        }
    }

    private void aturTabel() {
        tblObat.setRowHeight(24);
        tblKeranjang.setRowHeight(24);
        tblObat.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblKeranjang.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        ObatRenderer obat = new ObatRenderer();
        for (int i = 0; i < tblObat.getColumnCount(); i++) {
            tblObat.getColumnModel().getColumn(i).setCellRenderer(obat);
        }

        RupiahRenderer uang = new RupiahRenderer();
        tblKeranjang.getColumnModel().getColumn(2).setCellRenderer(uang);
        tblKeranjang.getColumnModel().getColumn(4).setCellRenderer(uang);
    }

    private void tampilObat(String kata) {
        DefaultTableModel model = (DefaultTableModel) tblObat.getModel();
        model.setRowCount(0);
        try {
            for (Object[] baris : controler.cariObat(kata)) {
                model.addRow(baris);
            }
        } catch (TransaksiException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Kesalahan", JOptionPane.ERROR_MESSAGE);
        }
    }

    private int jumlahDiKeranjang(String kode) {
        for (ItemKeranjang item : keranjang.getItems()) {
            if (item.getKodeObat().equals(kode)) {
                return item.getJumlah();
            }
        }
        return 0;
    }

    private void tambahKeKeranjang(int baris, int jumlah) {
        DefaultTableModel model = (DefaultTableModel) tblObat.getModel();
        String kode = model.getValueAt(baris, 0).toString();
        String nama = model.getValueAt(baris, 1).toString();
        double harga = ((Number) model.getValueAt(baris, 2)).doubleValue();
        int stok = ((Number) model.getValueAt(baris, 3)).intValue();
        Object kdl = model.getValueAt(baris, 4);

        if (kdl instanceof LocalDate && ((LocalDate) kdl).isBefore(LocalDate.now())) {
            JOptionPane.showMessageDialog(this, nama + " sudah kadaluarsa dan tidak boleh dijual.",
                    "Tidak bisa dijual", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (jumlahDiKeranjang(kode) + jumlah > stok) {
            JOptionPane.showMessageDialog(this, "Stok " + nama + " tidak cukup (tersedia " + stok + ").",
                    "Stok kurang", JOptionPane.WARNING_MESSAGE);
            return;
        }

        keranjang.tambahItem(new ItemKeranjang(kode, nama, harga, jumlah));
        spnJumlah.setValue(1);
        refreshKeranjang();
    }

    private void refreshKeranjang() {
        DefaultTableModel model = (DefaultTableModel) tblKeranjang.getModel();
        model.setRowCount(0);
        for (ItemKeranjang item : keranjang.getItems()) {
            model.addRow(new Object[]{item.getKodeObat(), item.getNamaObat(), item.getHarga(),
                item.getJumlah(), item.getSubtotal()});
        }
        lblTotalNilai.setText(rupiah(keranjang.hitungTotal()));
        hitungKembalian();
    }

    private void hitungKembalian() {
        double total = keranjang.hitungTotal();
        Pembayaran pembayaran = Pembayaran.dari(cmbMetode.getSelectedItem().toString());

        txtBayar.setEnabled(pembayaran.butuhKembalian());
        if (!pembayaran.butuhKembalian()) {
            txtBayar.setText("");
            lblKembalianNilai.setText(rupiah(0));
            lblKembalianNilai.setForeground(Color.BLACK);
            return;
        }

        double bayar = bacaBayar();
        lblKembalianNilai.setText(rupiah(pembayaran.hitungKembalian(total, bayar)));
        lblKembalianNilai.setForeground(bayar > 0 && !pembayaran.cukup(total, bayar) ? Color.RED : Color.BLACK);
    }

    private void transaksiBaru() {
        keranjang = new Transaksi();
        txtBayar.setText("");
        cmbMetode.setSelectedIndex(0);
        spnJumlah.setValue(1);
        refreshKeranjang();
        tampilObat(txtCari.getText().trim());
    }

    public FormKasir() {
        this(0);
    }

    public FormKasir(int idKasir) {
        this.idKasir = idKasir;
        initComponents();
        setLocationRelativeTo(null);
        aturTabel();
        tampilObat("");
        refreshKeranjang();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblJudul = new javax.swing.JLabel();
        lblCari = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        scrollObat = new javax.swing.JScrollPane();
        tblObat = new javax.swing.JTable();
        lblJumlah = new javax.swing.JLabel();
        spnJumlah = new javax.swing.JSpinner();
        btnTambah = new javax.swing.JButton();
        lblKeranjang = new javax.swing.JLabel();
        scrollKeranjang = new javax.swing.JScrollPane();
        tblKeranjang = new javax.swing.JTable();
        btnHapusItem = new javax.swing.JButton();
        btnKosongkan = new javax.swing.JButton();
        lblTotal = new javax.swing.JLabel();
        lblTotalNilai = new javax.swing.JLabel();
        lblMetode = new javax.swing.JLabel();
        cmbMetode = new javax.swing.JComboBox<>();
        lblBayar = new javax.swing.JLabel();
        txtBayar = new javax.swing.JTextField();
        lblKembalian = new javax.swing.JLabel();
        lblKembalianNilai = new javax.swing.JLabel();
        btnBayar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Kasir - Sistem Apotek");
        setPreferredSize(new java.awt.Dimension(1154, 640));

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblJudul.setText("Kasir - Transaksi Penjualan");

        lblCari.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblCari.setText("Cari Obat");

        txtCari.addActionListener(this::txtCariActionPerformed);

        btnCari.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnCari.setText("Cari");
        btnCari.addActionListener(this::btnCariActionPerformed);

        tblObat.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Kode", "Nama", "Harga", "Stok", "Kadaluarsa"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblObat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblObatMouseClicked(evt);
            }
        });
        scrollObat.setViewportView(tblObat);

        lblJumlah.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblJumlah.setText("Jumlah");

        spnJumlah.setModel(new javax.swing.SpinnerNumberModel(1, 1, 9999, 1));

        btnTambah.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnTambah.setText("Tambah ke Keranjang");
        btnTambah.addActionListener(this::btnTambahActionPerformed);

        lblKeranjang.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblKeranjang.setText("Keranjang");

        tblKeranjang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Kode", "Nama", "Harga", "Jumlah", "Subtotal"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollKeranjang.setViewportView(tblKeranjang);

        btnHapusItem.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnHapusItem.setText("Hapus Item");
        btnHapusItem.addActionListener(this::btnHapusItemActionPerformed);

        btnKosongkan.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnKosongkan.setText("Kosongkan");
        btnKosongkan.addActionListener(this::btnKosongkanActionPerformed);

        lblTotal.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblTotal.setText("Total");

        lblTotalNilai.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTotalNilai.setText("Rp 0");

        lblMetode.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblMetode.setText("Metode");

        cmbMetode.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "CASH", "QRIS" }));
        cmbMetode.addActionListener(this::cmbMetodeActionPerformed);

        lblBayar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblBayar.setText("Uang Dibayar");

        txtBayar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBayarKeyReleased(evt);
            }
        });

        lblKembalian.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblKembalian.setText("Kembalian");

        lblKembalianNilai.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblKembalianNilai.setText("Rp 0");

        btnBayar.setBackground(new java.awt.Color(46, 125, 50));
        btnBayar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnBayar.setForeground(new java.awt.Color(255, 255, 255));
        btnBayar.setText("BAYAR");
        btnBayar.addActionListener(this::btnBayarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblJudul)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblCari)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtCari)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnCari))
                            .addComponent(scrollObat, javax.swing.GroupLayout.DEFAULT_SIZE, 412, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblJumlah)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(spnJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnTambah)))
                        .addGap(20, 20, 20)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblKeranjang)
                            .addComponent(scrollKeranjang, javax.swing.GroupLayout.DEFAULT_SIZE, 412, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnHapusItem)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnKosongkan))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblTotal)
                                    .addComponent(lblMetode)
                                    .addComponent(lblBayar)
                                    .addComponent(lblKembalian))
                                .addGap(20, 20, 20)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblTotalNilai)
                                    .addComponent(cmbMetode, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtBayar)
                                    .addComponent(lblKembalianNilai)))
                            .addComponent(btnBayar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblJudul)
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblCari)
                            .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnCari))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(scrollObat)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblJumlah)
                            .addComponent(spnJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnTambah)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblKeranjang)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(scrollKeranjang, javax.swing.GroupLayout.DEFAULT_SIZE, 281, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnHapusItem)
                            .addComponent(btnKosongkan))
                        .addGap(15, 15, 15)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblTotal)
                            .addComponent(lblTotalNilai))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblMetode)
                            .addComponent(cmbMetode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblBayar)
                            .addComponent(txtBayar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblKembalian)
                            .addComponent(lblKembalianNilai))
                        .addGap(15, 15, 15)
                        .addComponent(btnBayar, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(15, 15, 15))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        tampilObat(txtCari.getText().trim());
    }//GEN-LAST:event_btnCariActionPerformed

    private void txtCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCariActionPerformed
        tampilObat(txtCari.getText().trim());
    }//GEN-LAST:event_txtCariActionPerformed

    private void tblObatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblObatMouseClicked
        if (evt.getClickCount() == 2) {
            int baris = tblObat.getSelectedRow();
            if (baris >= 0) {
                tambahKeKeranjang(baris, 1);
            }
        }
    }//GEN-LAST:event_tblObatMouseClicked

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        int baris = tblObat.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih obat di tabel terlebih dahulu.");
            return;
        }
        int jumlah = ((Number) spnJumlah.getValue()).intValue();
        tambahKeKeranjang(baris, jumlah);
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnHapusItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusItemActionPerformed
        int baris = tblKeranjang.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih item di keranjang yang ingin dihapus.");
            return;
        }
        keranjang.hapusItem(baris);
        refreshKeranjang();
    }//GEN-LAST:event_btnHapusItemActionPerformed

    private void btnKosongkanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKosongkanActionPerformed
        if (keranjang.getItems().isEmpty()) {
            return;
        }
        int ok = JOptionPane.showConfirmDialog(this, "Kosongkan seluruh keranjang?", "Konfirmasi",
                JOptionPane.YES_NO_OPTION);
        if (ok == JOptionPane.YES_OPTION) {
            keranjang.kosongkan();
            refreshKeranjang();
        }
    }//GEN-LAST:event_btnKosongkanActionPerformed

    private void cmbMetodeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbMetodeActionPerformed
        hitungKembalian();
    }//GEN-LAST:event_cmbMetodeActionPerformed

    private void txtBayarKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBayarKeyReleased
        hitungKembalian();
    }//GEN-LAST:event_txtBayarKeyReleased

    private void btnBayarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBayarActionPerformed
        if (keranjang.getItems().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Keranjang masih kosong.");
            return;
        }
        
        if (Sesi.getUser() == null) {
            JOptionPane.showMessageDialog(this, "Silakan login terlebih dahulu.");
            return;
        }

        Pembayaran pembayaran = Pembayaran.dari(cmbMetode.getSelectedItem().toString());
        double total = keranjang.hitungTotal();
        double bayar = bacaBayar();

        if (pembayaran.butuhKembalian() && !pembayaran.cukup(total, bayar)) {
            JOptionPane.showMessageDialog(this, "Uang yang dibayarkan kurang dari total belanja.",
                    "Pembayaran kurang", JOptionPane.WARNING_MESSAGE);
            txtBayar.requestFocus();
            return;
        }

        keranjang.setIdKasir(Sesi.getUser().getIdUser());
        keranjang.setMetode(pembayaran.getMetode());
        keranjang.setBayar(bayar);

        try {
            controler.simpan(keranjang);
        } catch (TransaksiException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Transaksi ditolak", JOptionPane.ERROR_MESSAGE);
            tampilObat(txtCari.getText().trim());
            return;
        }

        new StrukDialog(this, keranjang).setVisible(true);
        transaksiBaru();
    }//GEN-LAST:event_btnBayarActionPerformed

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(() -> new FormKasir().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBayar;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnHapusItem;
    private javax.swing.JButton btnKosongkan;
    private javax.swing.JButton btnTambah;
    private javax.swing.JComboBox<String> cmbMetode;
    private javax.swing.JLabel lblBayar;
    private javax.swing.JLabel lblCari;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblJumlah;
    private javax.swing.JLabel lblKembalian;
    private javax.swing.JLabel lblKembalianNilai;
    private javax.swing.JLabel lblKeranjang;
    private javax.swing.JLabel lblMetode;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JLabel lblTotalNilai;
    private javax.swing.JScrollPane scrollKeranjang;
    private javax.swing.JScrollPane scrollObat;
    private javax.swing.JSpinner spnJumlah;
    private javax.swing.JTable tblKeranjang;
    private javax.swing.JTable tblObat;
    private javax.swing.JTextField txtBayar;
    private javax.swing.JTextField txtCari;
    // End of variables declaration//GEN-END:variables
}
