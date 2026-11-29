package Model;

import java.time.LocalDateTime;

public class Retur {
    private int idRetur;
    private int idTransaksi;
    private String kodeObat;
    private String namaObat;
    private int jumlah;
    private String alasan;
    private LocalDateTime tanggal;
    private int idUser;
    private double nilaiRetur;

    public int getIdRetur() { return idRetur; }
    public void setIdRetur(int idRetur) { this.idRetur = idRetur; }
    public int getIdTransaksi() { return idTransaksi; }
    public void setIdTransaksi(int idTransaksi) { this.idTransaksi = idTransaksi; }
    public String getKodeObat() { return kodeObat; }
    public void setKodeObat(String kodeObat) { this.kodeObat = kodeObat; }
    public String getNamaObat() { return namaObat; }
    public void setNamaObat(String namaObat) { this.namaObat = namaObat; }
    public int getJumlah() { return jumlah; }
    public void setJumlah(int jumlah) { this.jumlah = jumlah; }
    public String getAlasan() { return alasan; }
    public void setAlasan(String alasan) { this.alasan = alasan; }    public LocalDateTime getTanggal() { return tanggal; }
    public void setTanggal(LocalDateTime tanggal) { this.tanggal = tanggal; }
    public int getIdUser() { return idUser; }
    public void setIdUser(int idUser) { this.idUser = idUser; }
    public double getNilaiRetur() { return nilaiRetur; }
    public void setNilaiRetur(double nilaiRetur) { this.nilaiRetur = nilaiRetur; }
}
