package View;

import Controler.TransaksiControler;
import Controler.TransaksiException;
import Model.ItemKeranjang;
import Model.Transaksi;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FormRiwayat extends javax.swing.JFrame {


    private final TransaksiControler ctrl = new TransaksiControler();
    private List<Transaksi> data = new ArrayList<>();
    private DefaultTableModel modelTrans;
    private DefaultTableModel modelDetail;

    public FormRiwayat() {
        initComponents();
        Tema.siapkanJendela(this, "Riwayat Transaksi", 980, 680);
        Tema.gayaScroll(scrTransaksi, tblTransaksi);
        Tema.gayaScroll(scrDetail, tblDetail);
        Tema.gayaTombol(btnRefresh, btnRefresh.getBackground());
        Tema.gayaTombol(btnStruk, btnStruk.getBackground());
        modelTrans = (DefaultTableModel) tblTransaksi.getModel();
        modelDetail = (DefaultTableModel) tblDetail.getModel();

        // Pilih transaksi -> tampilkan detailnya
        tblTransaksi.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                tampilDetail();
            }
        });
        muat();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        lblJudul = new javax.swing.JLabel();
        lblSub = new javax.swing.JLabel();
        pnlIsi = new javax.swing.JPanel();
        scrTransaksi = new javax.swing.JScrollPane();
        tblTransaksi = new javax.swing.JTable();
        pnlBawah = new javax.swing.JPanel();
        lblDetail = new javax.swing.JLabel();
        scrDetail = new javax.swing.JScrollPane();
        tblDetail = new javax.swing.JTable();
        pnlTombol = new javax.swing.JPanel();
        btnRefresh = new javax.swing.JButton();
        btnStruk = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Riwayat Transaksi");

        pnlHeader.setBackground(new java.awt.Color(19, 78, 74));
        pnlHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 24, 14, 24));
        pnlHeader.setLayout(new java.awt.GridLayout(0, 1));

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblJudul.setForeground(new java.awt.Color(255, 255, 255));
        lblJudul.setText("Riwayat Transaksi");
        pnlHeader.add(lblJudul);

        lblSub.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSub.setForeground(new java.awt.Color(204, 251, 241));
        lblSub.setText("Pilih transaksi untuk melihat detail dan struk");
        pnlHeader.add(lblSub);

        getContentPane().add(pnlHeader, java.awt.BorderLayout.NORTH);

        pnlIsi.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 20, 8, 20));
        pnlIsi.setOpaque(false);
        pnlIsi.setLayout(new java.awt.GridLayout(2, 1, 0, 12));

        tblTransaksi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Tanggal", "Kasir", "Metode", "Total", "Bayar", "Kembalian"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrTransaksi.setViewportView(tblTransaksi);

        pnlIsi.add(scrTransaksi);

        pnlBawah.setOpaque(false);
        pnlBawah.setLayout(new java.awt.BorderLayout(0, 6));

        lblDetail.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblDetail.setForeground(new java.awt.Color(19, 78, 74));
        lblDetail.setText("Detail Transaksi");
        pnlBawah.add(lblDetail, java.awt.BorderLayout.NORTH);

        tblDetail.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Kode", "Obat", "Harga", "Jumlah", "Subtotal"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrDetail.setViewportView(tblDetail);

        pnlBawah.add(scrDetail, java.awt.BorderLayout.CENTER);

        pnlIsi.add(pnlBawah);

        getContentPane().add(pnlIsi, java.awt.BorderLayout.CENTER);

        pnlTombol.setOpaque(false);
        pnlTombol.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 8));

        btnRefresh.setBackground(new java.awt.Color(37, 99, 235));
        btnRefresh.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnRefresh.setForeground(new java.awt.Color(255, 255, 255));
        btnRefresh.setText("Refresh");
        btnRefresh.addActionListener(this::btnRefreshActionPerformed);
        pnlTombol.add(btnRefresh);

        btnStruk.setBackground(new java.awt.Color(15, 118, 110));
        btnStruk.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnStruk.setForeground(new java.awt.Color(255, 255, 255));
        btnStruk.setText("Lihat Struk");
        btnStruk.addActionListener(this::btnStrukActionPerformed);
        pnlTombol.add(btnStruk);

        getContentPane().add(pnlTombol, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        muat();
    }//GEN-LAST:event_btnRefreshActionPerformed

    private void btnStrukActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnStrukActionPerformed
        lihatStruk();
    }//GEN-LAST:event_btnStrukActionPerformed

    private void muat() {
        try {
            data = ctrl.riwayat();
        } catch (TransaksiException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Gagal memuat riwayat", JOptionPane.ERROR_MESSAGE);
            return;
        }
        modelTrans.setRowCount(0);
        modelDetail.setRowCount(0);
        for (Transaksi t : data) {
            modelTrans.addRow(new Object[] {t.getIdTransaksi(), t.getTanggal().format(Tema.TGL_JAM),
                t.getNamaKasir(), t.getMetode(), Tema.rp(t.getTotal()), Tema.rp(t.getBayar()),
                "CASH".equals(t.getMetode()) ? Tema.rp(t.getKembalian()) : "-"});
        }
    }

    private void tampilDetail() {
        modelDetail.setRowCount(0);
        int b = tblTransaksi.getSelectedRow();
        if (b < 0 || b >= data.size()) {
            return;
        }
        Transaksi t = data.get(b);
        try {
            ctrl.ambilDetail(t);
        } catch (TransaksiException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Gagal memuat detail", JOptionPane.ERROR_MESSAGE);
            return;
        }
        for (ItemKeranjang i : t.getItems()) {
            modelDetail.addRow(new Object[] {i.getKodeObat(), i.getNamaObat(), Tema.rp(i.getHarga()),
                i.getJumlah(), Tema.rp(i.getSubtotal())});
        }
    }

    private void lihatStruk() {
        int b = tblTransaksi.getSelectedRow();
        if (b < 0 || b >= data.size()) {
            JOptionPane.showMessageDialog(this, "Pilih transaksi dulu");
            return;
        }
        Transaksi t = data.get(b);
        try {
            ctrl.ambilDetail(t);
        } catch (TransaksiException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Gagal memuat detail", JOptionPane.ERROR_MESSAGE);
            return;
        }
        StrukDialog.tampil(this, t);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnStruk;
    private javax.swing.JLabel lblDetail;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblSub;
    private javax.swing.JPanel pnlBawah;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlIsi;
    private javax.swing.JPanel pnlTombol;
    private javax.swing.JScrollPane scrDetail;
    private javax.swing.JScrollPane scrTransaksi;
    private javax.swing.JTable tblDetail;
    private javax.swing.JTable tblTransaksi;
    // End of variables declaration//GEN-END:variables
}
