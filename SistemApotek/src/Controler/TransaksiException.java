package Controler;

public class TransaksiException extends Exception {

    public TransaksiException(String pesan) {
        super(pesan);
    }

    public TransaksiException(String pesan, Throwable penyebab) {
        super(pesan, penyebab);
    }
}
