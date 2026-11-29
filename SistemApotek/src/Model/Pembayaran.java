
package Model;

public interface Pembayaran {

    String getMetode();

    boolean butuhKembalian();

    boolean cukup(double total, double bayar);

    double hitungKembalian(double total, double bayar);

    static Pembayaran dari(String metode) {
        if (metode == null) {
            throw new IllegalArgumentException("Metode pembayaran wajib dipilih.");
        }

        switch (metode.trim().toUpperCase()) {
            case "CASH":
                return new PembayaranCash();
            case "QRIS":
                return new PembayaranQRIS();
            default:
                throw new IllegalArgumentException("Metode pembayaran tidak dikenal: " + metode);
        }
    }
}
