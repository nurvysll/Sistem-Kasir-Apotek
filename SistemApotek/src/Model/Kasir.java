package Model;

public class Kasir extends User {

    public Kasir(int idUser, String username, String namaLengkap) {
        super(idUser, username, namaLengkap);
    }

    @Override
    public String getRole() {
        return "KASIR";
    }

    @Override
    public boolean bolehAkses(String menu) {
        return menu.equalsIgnoreCase("Kasir") || 
               menu.equalsIgnoreCase("Riwayat") || 
               menu.equalsIgnoreCase("Retur");
    }
}