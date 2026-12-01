package View;
import Controler.ObatControler;
import Model.Obat;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FormObat extends javax.swing.JFrame {
    
    private final ObatControler controler = new ObatControler();
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormObat.class.getName());
    
    private void tampilData(){
        isiTabel(controler.tampil());
    }
    
    private void isiTabel(ArrayList<Obat> daftar){
        DefaultTableModel model = new DefaultTableModel(new String[] {"Kode", "Nama", "Kategori", "Supplier", "Harga", "Stok", "Kadaluarsa"}, 0);
        for (Obat o : daftar){
            model.addRow(new Object[] {o.getKodeObat(), o.getNamaObat(), o.getIdKategori(), o.getIdSupplier(), o.getHarga(), o.getStok(), o.getKadaluarsa()});
        }
        tabelObat.setModel(model);
    }
    public FormObat() {
        initComponents();
        tampilData();
        setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        txtKode = new javax.swing.JLabel();
        txtNama = new javax.swing.JLabel();
        txtKategori = new javax.swing.JLabel();
        txtSupplier = new javax.swing.JLabel();
        txtHarga = new javax.swing.JLabel();
        txtStok = new javax.swing.JLabel();
        txtKadaluarsa = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelObat = new javax.swing.JTable();
        buttonReset = new javax.swing.JButton();
        buttonTambah = new javax.swing.JButton();
        isiKode = new javax.swing.JTextField();
        isiNama = new javax.swing.JTextField();
        isiKategori = new javax.swing.JTextField();
        isiSupplier = new javax.swing.JTextField();
        isiHarga = new javax.swing.JTextField();
        isiStok = new javax.swing.JTextField();
        isiKadaluarsa = new javax.swing.JTextField();
        isiCari = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        txtKode.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtKode.setText("Kode");

        txtNama.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtNama.setText("Nama");

        txtKategori.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtKategori.setText("ID Kategori");

        txtSupplier.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtSupplier.setText("ID Supplier");

        txtHarga.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtHarga.setText("Harga");

        txtStok.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtStok.setText("Stok");

        txtKadaluarsa.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtKadaluarsa.setText("Tanggal Kadaluarsa");

        tabelObat.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tabelObat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabelObatMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tabelObat);

        buttonReset.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        buttonReset.setText("Reset");

        buttonTambah.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        buttonTambah.setText("Tambah");
        buttonTambah.addActionListener(this::buttonTambahActionPerformed);

        isiKode.addActionListener(this::isiKodeActionPerformed);

        jButton1.setText("Ubah");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jButton2.setText("Hapus");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jButton3.setText("Cari");
        jButton3.addActionListener(this::jButton3ActionPerformed);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("Data Obat");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(txtKode)
                                        .addComponent(txtNama))
                                    .addGap(35, 35, 35)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(isiKode, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(isiNama, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(txtHarga)
                                    .addGap(37, 37, 37)
                                    .addComponent(isiHarga, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGap(42, 42, 42)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(txtKategori)
                                        .addComponent(txtSupplier))
                                    .addGap(39, 39, 39)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(isiKategori, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(isiSupplier, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(txtStok)
                                    .addGap(47, 47, 47)
                                    .addComponent(isiStok, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtKadaluarsa, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(isiKadaluarsa, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(jButton1)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(jButton2))))
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(isiCari, javax.swing.GroupLayout.PREFERRED_SIZE, 678, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jButton3))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(buttonTambah, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(buttonReset, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(32, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(isiCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton3))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtKadaluarsa)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(isiKadaluarsa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton2)
                            .addComponent(jButton1)))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtKategori)
                                    .addComponent(isiKategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtSupplier)
                                    .addComponent(isiSupplier, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtKode)
                                    .addComponent(isiKode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtNama)
                                    .addComponent(isiNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtHarga)
                            .addComponent(isiHarga, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtStok)
                            .addComponent(isiStok, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(buttonTambah, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(buttonReset, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(31, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void resetForm(){
        isiKode.setEditable(true);
        isiKode.setText("");
        isiNama.setText("");
        isiKategori.setText("");
        isiSupplier.setText("");
        isiHarga.setText("");
        isiStok.setText("");
        isiKadaluarsa.setText("");
        tabelObat.clearSelection();
    }
    
    private void buttonTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonTambahActionPerformed
        try {
            if (isiKode.getText().isBlank() || isiNama.getText().isBlank()){
                JOptionPane.showMessageDialog(this, "Kode dan nama wajib diisi");
                return;
            }
            Obat o = new Obat();
            o.setKodeObat(isiKode.getText().trim());
            o.setNamaObat(isiNama.getText().trim());
            o.setIdKategori(Integer.parseInt(isiKategori.getText().trim()));
            o.setIdSupplier(Integer.parseInt(isiSupplier.getText().trim()));
            o.setHarga(Double.parseDouble(isiHarga.getText().trim()));
            o.setStok(Integer.parseInt(isiStok.getText().trim()));
            o.setKadaluarsa(LocalDate.parse(isiKadaluarsa.getText().trim()));
            
            if (controler.tambah(o)) {
                JOptionPane.showMessageDialog(this, "Obat berhasil ditambahkan");
                tampilData();
                resetForm();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menambahkan.Kode mungkin sudah dipakai, atau ID kategori/supplier tidak ada.");
            }
        } catch (Exception e){
            JOptionPane.showMessageDialog(this, "Periksa input: ID, harga, dan stok harus angka; format tanggal yyyy-mm-dd (contoh 2027-12-31)");
        }
    }//GEN-LAST:event_buttonTambahActionPerformed

    private void isiKodeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_isiKodeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_isiKodeActionPerformed

    private void tabelObatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabelObatMouseClicked
        int baris = tabelObat.getSelectedRow();
        if (baris < 0) return;
        isiKode.setText(tabelObat.getValueAt(baris, 0).toString());
        isiNama.setText(tabelObat.getValueAt(baris, 1).toString());
        isiKategori.setText(tabelObat.getValueAt(baris, 2).toString());
        isiSupplier.setText(tabelObat.getValueAt(baris, 3).toString());
        isiHarga.setText(tabelObat.getValueAt(baris, 4).toString());
        isiStok.setText(tabelObat.getValueAt(baris, 5).toString());
        isiKadaluarsa.setText(tabelObat.getValueAt(baris, 6).toString());
    }//GEN-LAST:event_tabelObatMouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        if (isiKode.getText().isBlank()){
            JOptionPane.showMessageDialog(this, "Pilih obat di tabel dul");
            return;
        }
        try {
            Obat o = new Obat();
            o.setKodeObat(isiKode.getText().trim());
            o.setNamaObat(isiNama.getText().trim());
            o.setIdKategori(Integer.parseInt(isiKategori.getText().trim()));
            o.setIdSupplier(Integer.parseInt(isiSupplier.getText().trim()));
            o.setHarga(Double.parseDouble(isiHarga.getText().trim()));
            o.setStok(Integer.parseInt(isiStok.getText().trim()));
            o.setKadaluarsa(LocalDate.parse(isiKadaluarsa.getText().trim()));
            
            if (controler.ubah(o)){
                JOptionPane.showMessageDialog(this, "Obat berhasil diubah");
                tampilData();
                resetForm();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal mengubah obat");
            }
        } catch (Exception e){
            JOptionPane.showMessageDialog(this, "Periksa input: ID, harga, dan stok harus angka; format tanggal yyyy-mm-dd (Contoh 2027-12-31");
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        if(isiKode.getText().trim().isBlank()){
            JOptionPane.showMessageDialog(this, "Pilih obat di tabel dulu");
            return;
        }
        int konfirmasi = JOptionPane.showConfirmDialog(this, "Hapus obat " + isiNama.getText() + "?", "Konfirmasi", JOptionPane.YES_NO_CANCEL_OPTION);
        if (konfirmasi != JOptionPane.YES_OPTION){
            return;
        }
        
        if (controler.hapus(isiKode.getText().trim())){
            tampilData();
            resetForm();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menghapus. Obat ini mungkin sudah dipakai di transaksi.");
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        isiTabel(controler.cari(isiCari.getText().trim()));
    }//GEN-LAST:event_jButton3ActionPerformed
    public static void main(String args[]) {
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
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

        java.awt.EventQueue.invokeLater(() -> new FormObat().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton buttonReset;
    private javax.swing.JButton buttonTambah;
    private javax.swing.JTextField isiCari;
    private javax.swing.JTextField isiHarga;
    private javax.swing.JTextField isiKadaluarsa;
    private javax.swing.JTextField isiKategori;
    private javax.swing.JTextField isiKode;
    private javax.swing.JTextField isiNama;
    private javax.swing.JTextField isiStok;
    private javax.swing.JTextField isiSupplier;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabelObat;
    private javax.swing.JLabel txtHarga;
    private javax.swing.JLabel txtKadaluarsa;
    private javax.swing.JLabel txtKategori;
    private javax.swing.JLabel txtKode;
    private javax.swing.JLabel txtNama;
    private javax.swing.JLabel txtStok;
    private javax.swing.JLabel txtSupplier;
    // End of variables declaration//GEN-END:variables
}
