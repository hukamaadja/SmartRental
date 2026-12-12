package com.mycompany.smartrental.model;

public class Pelanggan extends User {
    private String noTelepon;
    private String noIdentitas;

    public Pelanggan(String idUser, String username, String password, String namaLengkap, String noTelepon,
            String noIdentitas) {
        super(idUser, username, password, namaLengkap);
        this.noTelepon = noTelepon;
        this.noIdentitas = noIdentitas;
    }

    public String getNoTelepon() {
        return noTelepon;
    }

    public void setNoTelepon(String noTelepon) {
        this.noTelepon = noTelepon;
    }

    public String getNoIdentitas() {
        return noIdentitas;
    }

    @Override
    public String getRole() {
        return "PELANGGAN";
    }

    @Override
    public String toString() {
        return getNamaLengkap() + " (" + noTelepon + ")";
    }
}
