package Model;

import java.time.LocalDate;
public class Obat {
    private String kodeObat;
    private String namaObat;
    private int idKategori;
    private int idSupplier;
    private double harga;
    private int stok;
    private LocalDate kadaluarsa;

    public String getKodeObat() {
        return kodeObat;
    }

    public void setKodeObat(String kodeObat) {
        this.kodeObat = kodeObat;
    }

    public String getNamaObat() {
        return namaObat;
    }

    public void setNamaObat(String namaObat) {
        this.namaObat = namaObat;
    }

    public int getIdKategori() {
        return idKategori;
    }

    public void setIdKategori(int idKategori) {
        this.idKategori = idKategori;
    }

    public int getIdSupplier() {
        return idSupplier;
    }

    public void setIdSupplier(int idSupplier) {
        this.idSupplier = idSupplier;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    public LocalDate getKadaluarsa() {
        return kadaluarsa;
    }

    public void setKadaluarsa(LocalDate kadaluarsa) {
        this.kadaluarsa = kadaluarsa;
    } 
}
