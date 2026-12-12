package com.mycompany.smartrental.model;

public abstract class ItemSewa implements BisaDisewa {
    private String idItem;
    private String namaItem;
    private double hargaPerHari;
    private boolean tersedia;

    public ItemSewa(String idItem, String namaItem, double hargaPerHari) {
        this.idItem = idItem;
        this.namaItem = namaItem;
        setHargaPerHari(hargaPerHari);
        this.tersedia = true;
    }

    public String getIdItem() {
        return idItem;
    }

    public void setIdItem(String idItem) {
        this.idItem = idItem;
    }

    public String getNamaItem() {
        return namaItem;
    }

    public void setNamaItem(String namaItem) {
        this.namaItem = namaItem;
    }

    public double getHargaPerHari() {
        return hargaPerHari;
    }

    public void setHargaPerHari(double hargaPerHari) {
        if (hargaPerHari <= 0) {
            throw new IllegalArgumentException("Harga sewa per hari harus lebih dari 0.");
        }
        this.hargaPerHari = hargaPerHari;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    public String getStatusText() {
        return tersedia ? "Tersedia" : "Disewa";
    }

    public abstract String getJenisItem();

    public abstract String getInfoSpesifik();

    @Override
    public String toString() {
        return idItem + " - " + namaItem + " (Rp" + String.format("%,.0f", hargaPerHari) + "/hari)";
    }
}
