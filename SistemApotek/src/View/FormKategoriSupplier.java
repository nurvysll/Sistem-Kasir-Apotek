package View;
import Controler.KategoriControler;
import Controler.SupplierControler;
import Model.Kategori;
import Model.Supplier;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FormKategoriSupplier extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormKategoriSupplier.class.getName());
    
    private final KategoriControler kategoriControler = new KategoriControler();
    private final SupplierControler supplierControler = new SupplierControler();

    public FormKategoriSupplier() {
    initComponents();
    tampilKategori();
    tampilSupplier();
}
    
    private void tampilKategori() {
    DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Nama Kategori"}, 0);
    for (Kategori k : kategoriControler.tampil()) {
        model.addRow(new Object[]{k.getId(), k.getNamaKategori()});
    }
    tabelKategori.setModel(model);
}

    private void tblKategoriMouseClicked(java.awt.event.MouseEvent evt) {
        int baris = tabelKategori.getSelectedRow();
        if (baris < 0) return;
        isiKategori.setText(tabelKategori.getValueAt(baris, 1).toString());
    }

    private void btnTambahKategoriActionPerformed(java.awt.event.ActionEvent evt) {
        String nama = isiKategori.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama kategori wajib diisi");
            return;
        }
        if (kategoriControler.tambah(new Kategori(0, nama))) {
            tampilKategori();
            isiKategori.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menambah. Nama kategori mungkin sudah ada.");
        }
    }

    private void btnUbahKategoriActionPerformed(java.awt.event.ActionEvent evt) {
        int baris = tabelKategori.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih kategori di tabel dulu");
            return;
        }
        String nama = isiKategori.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama kategori wajib diisi");
            return;
        }
        int id = Integer.parseInt(tabelKategori.getValueAt(baris, 0).toString());
        if (kategoriControler.ubah(new Kategori(id, nama))) {
            tampilKategori();
            isiKategori.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Gagal mengubah kategori");
        }
    }

    private void btnHapusKategoriActionPerformed(java.awt.event.ActionEvent evt) {
        int baris = tabelKategori.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih kategori di tabel dulu");
            return;
        }
        int yakin = JOptionPane.showConfirmDialog(this, "Hapus kategori ini?", "Konfirmasi",
            JOptionPane.YES_NO_OPTION);
        if (yakin != JOptionPane.YES_OPTION) return;
        int id = Integer.parseInt(tabelKategori.getValueAt(baris, 0).toString());
        if (kategoriControler.hapus(id)) {
            tampilKategori();
            isiKategori.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menghapus. Kategori ini masih dipakai oleh data obat.");
        }
    }

    private void btnResetKategoriActionPerformed(java.awt.event.ActionEvent evt) {
        isiKategori.setText("");
        tabelKategori.clearSelection();
    }
    
    private void tampilSupplier() {
        DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Nama", "Telepon", "Alamat"}, 0);
        for (Supplier s : supplierControler.tampil()) {
            model.addRow(new Object[]{s.getId(), s.getNama(), s.getTelepon(), s.getAlamat()});
        }
        tabelSupplier.setModel(model);
    }

    private void tblSupplierMouseClicked(java.awt.event.MouseEvent evt) {
        int baris = tabelSupplier.getSelectedRow();
        if (baris < 0) return;
        isiSupplier.setText(tabelSupplier.getValueAt(baris, 1).toString());
        Object telp = tabelSupplier.getValueAt(baris, 2);
        Object alamat = tabelSupplier.getValueAt(baris, 3);
        noSupplier.setText(telp == null ? "" : telp.toString());
        alamatSupplier.setText(alamat == null ? "" : alamat.toString());
    }

    private void btnTambahSupplierActionPerformed(java.awt.event.ActionEvent evt) {
        String nama = isiSupplier.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama supplier wajib diisi");
            return;
        }
        Supplier s = new Supplier(0, nama, noSupplier.getText().trim(), alamatSupplier.getText().trim());
        if (supplierControler.tambah(s)) {
            tampilSupplier();
            kosongkanSupplier();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menambah supplier");
        }
}

    private void btnUbahSupplierActionPerformed(java.awt.event.ActionEvent evt) {
        int baris = tabelSupplier.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih supplier di tabel dulu");
            return;
        }
        String nama = isiSupplier.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama supplier wajib diisi");
            return;
        }
        int id = Integer.parseInt(tabelSupplier.getValueAt(baris, 0).toString());
        Supplier s = new Supplier(id, nama, noSupplier.getText().trim(), alamatSupplier.getText().trim());
        if (supplierControler.ubah(s)) {
            tampilSupplier();
            kosongkanSupplier();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal mengubah supplier");
        }
    }

    private void btnHapusSupplierActionPerformed(java.awt.event.ActionEvent evt) {
        int baris = tabelSupplier.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih supplier di tabel dulu");
            return;
        }
        int yakin = JOptionPane.showConfirmDialog(this, "Hapus supplier ini?", "Konfirmasi",
                JOptionPane.YES_NO_OPTION);
        if (yakin != JOptionPane.YES_OPTION) return;
        int id = Integer.parseInt(tabelSupplier.getValueAt(baris, 0).toString());
        if (supplierControler.hapus(id)) {
            tampilSupplier();
            kosongkanSupplier();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menghapus. Supplier ini masih dipakai oleh data obat.");
        }
}

    private void btnResetSupplierActionPerformed(java.awt.event.ActionEvent evt) {
        kosongkanSupplier();
        tabelSupplier.clearSelection();
    }

    private void kosongkanSupplier() {
        isiSupplier.setText("");
        noSupplier.setText("");
        alamatSupplier.setText("");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        panelKategori = new javax.swing.JPanel();
        namaKategori = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelKategori = new javax.swing.JTable();
        buttonTambahKategori = new javax.swing.JButton();
        buttonUbahKategori = new javax.swing.JButton();
        buttonHapusKategori = new javax.swing.JButton();
        buttonResetKategori = new javax.swing.JButton();
        isiKategori = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        panelKategori1 = new javax.swing.JPanel();
        namaSupplier = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tabelSupplier = new javax.swing.JTable();
        buttonUbahSupplier = new javax.swing.JButton();
        buttonHapusSupplier = new javax.swing.JButton();
        buttonResetSupplier = new javax.swing.JButton();
        buttonTambahSupplier = new javax.swing.JButton();
        isiSupplier = new javax.swing.JTextField();
        noSupplier = new javax.swing.JTextField();
        alamatSupplier = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(jTable2);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        namaKategori.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        namaKategori.setText("Kategori");

        tabelKategori.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tabelKategori);

        buttonTambahKategori.setText("Tambah");
        buttonTambahKategori.addActionListener(this::buttonTambahKategoriActionPerformed);

        buttonUbahKategori.setText("Ubah");

        buttonHapusKategori.setText("Hapus");

        buttonResetKategori.setText("Reset");

        isiKategori.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                isiKategoriMouseClicked(evt);
            }
        });

        jLabel4.setText("Nama Kategori");

        javax.swing.GroupLayout panelKategoriLayout = new javax.swing.GroupLayout(panelKategori);
        panelKategori.setLayout(panelKategoriLayout);
        panelKategoriLayout.setHorizontalGroup(
            panelKategoriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelKategoriLayout.createSequentialGroup()
                .addGroup(panelKategoriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelKategoriLayout.createSequentialGroup()
                        .addGap(184, 184, 184)
                        .addComponent(namaKategori))
                    .addGroup(panelKategoriLayout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addGroup(panelKategoriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(panelKategoriLayout.createSequentialGroup()
                                .addComponent(buttonTambahKategori)
                                .addGap(30, 30, 30)
                                .addComponent(buttonUbahKategori)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 27, Short.MAX_VALUE)
                                .addComponent(buttonHapusKategori)
                                .addGap(26, 26, 26)
                                .addComponent(buttonResetKategori))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addGroup(panelKategoriLayout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addGap(18, 18, 18)
                                .addComponent(isiKategori)))))
                .addGap(0, 51, Short.MAX_VALUE))
        );
        panelKategoriLayout.setVerticalGroup(
            panelKategoriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelKategoriLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(namaKategori)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 313, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(panelKategoriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(isiKategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(14, 14, 14)
                .addGroup(panelKategoriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(buttonTambahKategori)
                    .addComponent(buttonUbahKategori)
                    .addComponent(buttonHapusKategori)
                    .addComponent(buttonResetKategori))
                .addContainerGap(25, Short.MAX_VALUE))
        );

        namaSupplier.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        namaSupplier.setText("Supplier");

        tabelSupplier.setModel(new javax.swing.table.DefaultTableModel(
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
        tabelSupplier.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabelSupplierMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(tabelSupplier);

        buttonUbahSupplier.setText("Ubah");
        buttonUbahSupplier.addActionListener(this::buttonUbahSupplierActionPerformed);

        buttonHapusSupplier.setText("Hapus");
        buttonHapusSupplier.addActionListener(this::buttonHapusSupplierActionPerformed);

        buttonResetSupplier.setText("Reset");
        buttonResetSupplier.addActionListener(this::buttonResetSupplierActionPerformed);

        buttonTambahSupplier.setText("Tambah");
        buttonTambahSupplier.addActionListener(this::buttonTambahSupplierActionPerformed);

        isiSupplier.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                isiSupplierMouseClicked(evt);
            }
        });
        isiSupplier.addActionListener(this::isiSupplierActionPerformed);

        alamatSupplier.addActionListener(this::alamatSupplierActionPerformed);

        jLabel1.setText("Nama Supplier");

        jLabel2.setText("No. Telepon");

        jLabel3.setText("Alamat");

        javax.swing.GroupLayout panelKategori1Layout = new javax.swing.GroupLayout(panelKategori1);
        panelKategori1.setLayout(panelKategori1Layout);
        panelKategori1Layout.setHorizontalGroup(
            panelKategori1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelKategori1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(namaSupplier)
                .addGap(195, 195, 195))
            .addGroup(panelKategori1Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(panelKategori1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(panelKategori1Layout.createSequentialGroup()
                        .addComponent(buttonTambahSupplier)
                        .addGap(30, 30, 30)
                        .addComponent(buttonUbahSupplier)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(buttonHapusSupplier)
                        .addGap(31, 31, 31)
                        .addComponent(buttonResetSupplier))
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 389, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelKategori1Layout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addGroup(panelKategori1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3))
                        .addGap(18, 18, 18)
                        .addGroup(panelKategori1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(isiSupplier)
                            .addComponent(noSupplier)
                            .addComponent(alamatSupplier))))
                .addGap(0, 31, Short.MAX_VALUE))
        );
        panelKategori1Layout.setVerticalGroup(
            panelKategori1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelKategori1Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(namaSupplier)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 244, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(panelKategori1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(isiSupplier, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelKategori1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(noSupplier, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelKategori1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(alamatSupplier, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(19, 19, 19)
                .addGroup(panelKategori1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(buttonTambahSupplier)
                    .addComponent(buttonUbahSupplier)
                    .addComponent(buttonHapusSupplier)
                    .addComponent(buttonResetSupplier))
                .addContainerGap(30, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelKategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelKategori1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelKategori1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(panelKategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void buttonTambahKategoriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonTambahKategoriActionPerformed
        String nama = isiKategori.getText().trim();

        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama kategori wajib diisi");
            return;
        }

        if (kategoriControler.tambah(new Kategori(0, nama))) {
            tampilKategori();
            isiKategori.setText("");
        } else {
            JOptionPane.showMessageDialog(this,
                "Gagal menambah. Nama kategori mungkin sudah ada.");
        }
    }//GEN-LAST:event_buttonTambahKategoriActionPerformed

    private void buttonResetSupplierActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonResetSupplierActionPerformed
        kosongkanSupplier();
        tabelSupplier.clearSelection();
    }//GEN-LAST:event_buttonResetSupplierActionPerformed

    private void isiSupplierActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_isiSupplierActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_isiSupplierActionPerformed

    private void isiKategoriMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_isiKategoriMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_isiKategoriMouseClicked

    private void isiSupplierMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_isiSupplierMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_isiSupplierMouseClicked

    private void alamatSupplierActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_alamatSupplierActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_alamatSupplierActionPerformed

    private void buttonTambahSupplierActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonTambahSupplierActionPerformed
        String nama = isiSupplier.getText().trim();

        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama supplier wajib diisi");
            return;
        }

        Supplier s = new Supplier(
            0,
            nama,
            noSupplier.getText().trim(),
            alamatSupplier.getText().trim()
        );

        if (supplierControler.tambah(s)) {
            tampilSupplier();
            kosongkanSupplier();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menambah supplier");
        }
    }//GEN-LAST:event_buttonTambahSupplierActionPerformed

    private void tabelSupplierMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabelSupplierMouseClicked
        int baris = tabelSupplier.getSelectedRow();

        if (baris < 0) {
            return;
        }

        isiSupplier.setText(
            tabelSupplier.getValueAt(baris, 1).toString()
        );

        Object telp = tabelSupplier.getValueAt(baris, 2);
        Object alamat = tabelSupplier.getValueAt(baris, 3);

        noSupplier.setText(
            telp == null ? "" : telp.toString()
        );

        alamatSupplier.setText(
            alamat == null ? "" : alamat.toString()
        );
    }//GEN-LAST:event_tabelSupplierMouseClicked

    private void buttonUbahSupplierActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonUbahSupplierActionPerformed
        int baris = tabelSupplier.getSelectedRow();

        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih supplier di tabel dulu");
            return;
        }

        String nama = isiSupplier.getText().trim();

        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama supplier wajib diisi");
            return;
        }

        int id = Integer.parseInt(
            tabelSupplier.getValueAt(baris, 0).toString()
        );

        Supplier s = new Supplier(
            id,
            nama,
            noSupplier.getText().trim(),
            alamatSupplier.getText().trim()
        );

        if (supplierControler.ubah(s)) {
            tampilSupplier();
            kosongkanSupplier();
            tabelSupplier.clearSelection();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal mengubah supplier");
        }
    }//GEN-LAST:event_buttonUbahSupplierActionPerformed

    private void buttonHapusSupplierActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonHapusSupplierActionPerformed
        int baris = tabelSupplier.getSelectedRow();

        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih supplier di tabel dulu");
            return;
        }

        int yakin = JOptionPane.showConfirmDialog(
            this,
            "Hapus supplier ini?",
            "Konfirmasi",
            JOptionPane.YES_NO_OPTION
        );

        if (yakin != JOptionPane.YES_OPTION) {
            return;
        }

        int id = Integer.parseInt(
            tabelSupplier.getValueAt(baris, 0).toString()
        );

        if (supplierControler.hapus(id)) {
            tampilSupplier();
            kosongkanSupplier();
            tabelSupplier.clearSelection();
        } else {
            JOptionPane.showMessageDialog(
                this,
                "Gagal menghapus. Supplier ini masih dipakai oleh data obat."
            );
        }
    }//GEN-LAST:event_buttonHapusSupplierActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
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

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FormKategoriSupplier().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField alamatSupplier;
    private javax.swing.JButton buttonHapusKategori;
    private javax.swing.JButton buttonHapusSupplier;
    private javax.swing.JButton buttonResetKategori;
    private javax.swing.JButton buttonResetSupplier;
    private javax.swing.JButton buttonTambahKategori;
    private javax.swing.JButton buttonTambahSupplier;
    private javax.swing.JButton buttonUbahKategori;
    private javax.swing.JButton buttonUbahSupplier;
    private javax.swing.JTextField isiKategori;
    private javax.swing.JTextField isiSupplier;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable2;
    private javax.swing.JLabel namaKategori;
    private javax.swing.JLabel namaSupplier;
    private javax.swing.JTextField noSupplier;
    private javax.swing.JPanel panelKategori;
    private javax.swing.JPanel panelKategori1;
    private javax.swing.JTable tabelKategori;
    private javax.swing.JTable tabelSupplier;
    // End of variables declaration//GEN-END:variables
}
