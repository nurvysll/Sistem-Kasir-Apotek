package Model;

public abstract class User {
    protected int idUser;
    protected String username;
    protected String namaLengkap;

    public User(int idUser, String username, String namaLengkap) {
        this.idUser = idUser;
        this.username = username;
        this.namaLengkap = namaLengkap;
    }

    public int getIdUser() {
        return idUser;
    }

    public String getUsername() {
        return username;
    }

    public String getNamaLengkap() {
        return namaLengkap;
    }

    public abstract String getRole();
    public abstract boolean bolehAkses(String menu);
}