package Model;

public class Admin extends User {

    public Admin(int idUser, String username, String namaLengkap) {
        super(idUser, username, namaLengkap);
    }

    @Override
    public String getRole() {
        return "ADMIN";
    }

    @Override
    public boolean bolehAkses(String menu) {
        return true;
    }
}