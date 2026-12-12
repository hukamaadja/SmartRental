package com.mycompany.smartrental.model;

public class Mobil extends ItemSewa {
    private int kapasitasPenumpang;
    private boolean lepasKunci;
    private static final double BIAYA_SOPIR_PER_HARI = 150000;

    public Mobil(String idItem, String namaItem, double hargaPerHari, int kapasitasPenumpang, boolean lepasKunci) {
        super(idItem, namaItem, hargaPerHari);
        this.kapasitasPenumpang = kapasitasPenumpang;
        this.lepasKunci = lepasKunci;
    }

    public int getKapasitasPenumpang() {
        return kapasitasPenumpang;
    }

    public void setKapasitasPenumpang(int kapasitasPenumpang) {
        this.kapasitasPenumpang = kapasitasPenumpang;
    }

    public boolean isLepasKunci() {
        return lepasKunci;
    }

    public void setLepasKunci(boolean lepasKunci) {
        this.lepasKunci = lepasKunci;
    }

    @Override
    public double hitungBiayaSewa(int durasiHari) {
        double total = getHargaPerHari() * durasiHari;
        if (!lepasKunci) {
            total += BIAYA_SOPIR_PER_HARI * durasiHari;
        }
        return total;
    }

    @Override
    public double hitungDenda(int hariTerlambat) {
        if (hariTerlambat <= 0)
            return 0;
        return (getHargaPerHari() * 0.20) * hariTerlambat;
    }

    @Override
    public String getJenisItem() {
        return "Mobil";
    }

    @Override
    public String getInfoSpesifik() {
        String layanan = lepasKunci ? "Lepas Kunci" : "Dengan Sopir (+Rp150rb/hari)";
        return kapasitasPenumpang + " Kursi | " + layanan;
    }
}
