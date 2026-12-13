package com.mycompany.smartrental.model;

public class Admin extends User {
    private String kodeAdmin;

    public Admin(String idUser, String username, String password, String namaLengkap, String kodeAdmin) {
        super(idUser, username, password, namaLengkap);
        this.kodeAdmin = kodeAdmin;
    }

    public String getKodeAdmin() {
        return kodeAdmin;
    }

    @Override
    public String getRole() {
        return "ADMIN";
    }
}
