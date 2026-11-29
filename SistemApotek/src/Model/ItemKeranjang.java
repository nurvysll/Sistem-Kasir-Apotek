package Model;

public class ItemKeranjang {
    private String kodeObat;
    private String namaObat;
    private double harga;
    private int jumlah;
    private int jumlahRetur;
    private int idDetail;

    public ItemKeranjang() {
    }

    public ItemKeranjang(String kodeObat, String namaObat, double harga, int jumlah) {
        this.kodeObat = kodeObat;
        this.namaObat = namaObat;
        this.harga = harga;
        this.jumlah = jumlah;
    }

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

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public int getJumlahRetur() {
        return jumlahRetur;
    }

    public void setJumlahRetur(int jumlahRetur) {
        this.jumlahRetur = jumlahRetur;
    }
    
    public int getIdDetail() {
        return idDetail;
    }

    public void setIdDetail(int idDetail) {
        this.idDetail = idDetail;
    }

    public int getSisaRetur() {
        return Math.max(0, jumlah - jumlahRetur);
    }

    public double getSubtotal() {
        return harga * jumlah;
    }
}