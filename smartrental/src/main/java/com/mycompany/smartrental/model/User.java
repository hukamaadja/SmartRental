package com.mycompany.smartrental.model;

public abstract class User {
    private String idUser;
    private String username;
    private String password;
    private String namaLengkap;

    public User(String idUser, String username, String password, String namaLengkap) {
        this.idUser = idUser;
        this.username = username;
        this.password = password;
        this.namaLengkap = namaLengkap;
    }

    public String getIdUser() {
        return idUser;
    }

    public String getUsername() {
        return username;
    }

    public String getNamaLengkap() {
        return namaLengkap;
    }

    public void setNamaLengkap(String namaLengkap) {
        this.namaLengkap = namaLengkap;
    }

    public boolean validasiPassword(String inputPassword) {
        return this.password != null && this.password.equals(inputPassword);
    }

    public abstract String getRole();
}
