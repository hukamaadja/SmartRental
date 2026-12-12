package com.mycompany.smartrental.model;

public class AlatCamping extends ItemSewa {
    private String kategoriAlat;
    private double beratKg;

    public AlatCamping(String idItem, String namaItem, double hargaPerHari, String kategoriAlat, double beratKg) {
        super(idItem, namaItem, hargaPerHari);
        this.kategoriAlat = kategoriAlat;
        this.beratKg = beratKg;
    }

    public String getKategoriAlat() {
        return kategoriAlat;
    }

    public void setKategoriAlat(String kategoriAlat) {
        this.kategoriAlat = kategoriAlat;
    }

    public double getBeratKg() {
        return beratKg;
    }

    public void setBeratKg(double beratKg) {
        this.beratKg = beratKg;
    }

    @Override
    public double hitungBiayaSewa(int durasiHari) {
        if (durasiHari <= 2) {
            return getHargaPerHari() * durasiHari;
        }
        double biayaNormal = getHargaPerHari() * 2;
        double biayaDiskon = (getHargaPerHari() * 0.85) * (durasiHari - 2);
        return biayaNormal + biayaDiskon;
    }

    @Override
    public double hitungDenda(int hariTerlambat) {
        if (hariTerlambat <= 0)
            return 0;
        return (getHargaPerHari() * 0.10) * hariTerlambat;
    }

    @Override
    public String getJenisItem() {
        return "Alat Camping";
    }

    @Override
    public String getInfoSpesifik() {
        return "Kategori: " + kategoriAlat + " | Berat: " + beratKg + " kg";
    }
}
