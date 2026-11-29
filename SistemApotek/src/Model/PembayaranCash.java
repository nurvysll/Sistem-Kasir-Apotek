package Model;

public class PembayaranCash implements Pembayaran {

    @Override
    public String getMetode() {
        return "CASH";
    }

    @Override
    public boolean butuhKembalian() {
        return true;
    }

    @Override
    public boolean cukup(double total, double bayar) {
        return bayar >= total;
    }

    @Override
    public double hitungKembalian(double total, double bayar) {
        return Math.max(0, bayar - total);
    }
}
