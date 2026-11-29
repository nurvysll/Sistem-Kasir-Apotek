package Model;

public class PembayaranQRIS implements Pembayaran {

    @Override
    public String getMetode() {
        return "QRIS";
    }

    @Override
    public boolean butuhKembalian() {
        return false;
    }

    @Override
    public boolean cukup(double total, double bayar) {
        return true;
    }

    @Override
    public double hitungKembalian(double total, double bayar) {
        return 0;
    }
}
