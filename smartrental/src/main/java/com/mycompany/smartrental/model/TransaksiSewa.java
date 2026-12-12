package com.mycompany.smartrental.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class TransaksiSewa {
    private String idTransaksi;
    private Pelanggan penyewa;
    private ItemSewa item;
    private LocalDate tanggalSewa;
    private LocalDate tanggalJatuhTempo;
    private LocalDate tanggalKembaliAktual;
    private int durasiHari;
    private double totalBiaya;
    private double denda;
    private String status;

    public TransaksiSewa(String idTransaksi, Pelanggan penyewa, ItemSewa item, LocalDate tanggalSewa, int durasiHari) {
        if (!item.isTersedia()) {
            throw new IllegalStateException("Item " + item.getNamaItem() + " sedang tidak tersedia.");
        }
        if (durasiHari <= 0) {
            throw new IllegalArgumentException("Durasi sewa minimal 1 hari.");
        }

        this.idTransaksi = idTransaksi;
        this.penyewa = penyewa;
        this.item = item;
        this.tanggalSewa = tanggalSewa;
        this.durasiHari = durasiHari;
        this.tanggalJatuhTempo = tanggalSewa.plusDays(durasiHari);

        this.totalBiaya = item.hitungBiayaSewa(durasiHari);
        this.denda = 0;
        this.status = "AKTIF";

        this.item.setTersedia(false);
    }

    public double estimasiDenda(LocalDate tanggalKembali) {
        long selisihHari = ChronoUnit.DAYS.between(tanggalJatuhTempo, tanggalKembali);
        int hariTerlambat = (int) Math.max(0, selisihHari);
        return item.hitungDenda(hariTerlambat);
    }

    public double prosesPengembalian(LocalDate tanggalKembali) {
        if ("SELESAI".equals(this.status)) {
            return this.denda;
        }
        this.tanggalKembaliAktual = tanggalKembali;
        this.denda = estimasiDenda(tanggalKembali);
        this.status = "SELESAI";
        this.item.setTersedia(true);
        return this.denda;
    }

    public String getIdTransaksi() {
        return idTransaksi;
    }

    public Pelanggan getPenyewa() {
        return penyewa;
    }

    public String getNamaPenyewa() {
        return penyewa.getNamaLengkap();
    }

    public ItemSewa getItem() {
        return item;
    }

    public String getNamaItemSewa() {
        return item.getNamaItem();
    }

    public String getJenisItemSewa() {
        return item.getJenisItem();
    }

    public LocalDate getTanggalSewa() {
        return tanggalSewa;
    }

    public LocalDate getTanggalJatuhTempo() {
        return tanggalJatuhTempo;
    }

    public LocalDate getTanggalKembaliAktual() {
        return tanggalKembaliAktual;
    }

    public int getDurasiHari() {
        return durasiHari;
    }

    public double getTotalBiaya() {
        return totalBiaya;
    }

    public double getDenda() {
        return denda;
    }

    public double getTotalAkhir() {
        return totalBiaya + denda;
    }

    public String getStatus() {
        return status;
    }
}
