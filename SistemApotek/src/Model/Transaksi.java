package Model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Transaksi {
    private int id;
    private LocalDateTime tanggal = LocalDateTime.now();
    private int idKasir;
    private String namaKasir;
    private double total;
    private String metode = "CASH";
    private double bayar;
    private double kembalian;
    private final List<ItemKeranjang> items = new ArrayList<>();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdTransaksi() {
        return id;
    }
    
    public String getNamaKasir() {
        return namaKasir;
    }

    public void setNamaKasir(String namaKasir) {
        this.namaKasir = namaKasir;
    }

    public LocalDateTime getTanggal() {
        return tanggal;
    }

    public void setTanggal(LocalDateTime tanggal) {
        this.tanggal = tanggal;
    }

    public int getIdKasir() {
        return idKasir;
    }

    public void setIdKasir(int idKasir) {
        this.idKasir = idKasir;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getMetode() {
        return metode;
    }

    public void setMetode(String metode) {
        this.metode = metode;
    }

    public double getBayar() {
        return bayar;
    }

    public void setBayar(double bayar) {
        this.bayar = bayar;
    }

    public double getKembalian() {
        return kembalian;
    }

    public void setKembalian(double kembalian) {
        this.kembalian = kembalian;
    }

    public List<ItemKeranjang> getItems() {
        return Collections.unmodifiableList(items);
    }

    public void tambahItem(ItemKeranjang baru) {
        for (ItemKeranjang item : items) {
            if (item.getKodeObat().equals(baru.getKodeObat())) {
                item.setJumlah(item.getJumlah() + baru.getJumlah());
                return;
            }
        }
        items.add(baru);
    }

    public void hapusItem(int index) {
        items.remove(index);
    }

    public void kosongkan() {
        items.clear();
    }

    public double hitungTotal() {
        double hasil = 0;

        for (ItemKeranjang item : items) {
            hasil += item.getSubtotal();
        }

        total = hasil;
        return hasil;
    }
}
