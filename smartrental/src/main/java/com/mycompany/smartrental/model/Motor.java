package com.mycompany.smartrental.model;

public class Motor extends ItemSewa {
    private int ccMesin;
    private int jumlahHelm;

    public Motor(String idItem, String namaItem, double hargaPerHari, int ccMesin, int jumlahHelm) {
        super(idItem, namaItem, hargaPerHari);
        this.ccMesin = ccMesin;
        this.jumlahHelm = jumlahHelm;
    }

    public int getCcMesin() {
        return ccMesin;
    }

    public void setCcMesin(int ccMesin) {
        this.ccMesin = ccMesin;
    }

    public int getJumlahHelm() {
        return jumlahHelm;
    }

    public void setJumlahHelm(int jumlahHelm) {
        this.jumlahHelm = jumlahHelm;
    }

    @Override
    public double hitungBiayaSewa(int durasiHari) {
        double total = getHargaPerHari() * durasiHari;
        if (durasiHari >= 3) {
            total *= 0.90;
        }
        return total;
    }

    @Override
    public double hitungDenda(int hariTerlambat) {
        if (hariTerlambat <= 0)
            return 0;
        return 25000 * hariTerlambat;
    }

    @Override
    public String getJenisItem() {
        return "Motor";
    }

    @Override
    public String getInfoSpesifik() {
        return ccMesin + " CC | Termasuk " + jumlahHelm + " Helm";
    }
}
