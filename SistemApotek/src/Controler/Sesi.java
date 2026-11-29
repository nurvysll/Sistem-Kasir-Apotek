package Controler;

import Model.User;

public class Sesi {
    private static User userLogin;

    public static void setUser(User user) {
        userLogin = user;
    }

    public static User getUser() {
        return userLogin;
    }

    public static void logout() {
        userLogin = null;
    }
}