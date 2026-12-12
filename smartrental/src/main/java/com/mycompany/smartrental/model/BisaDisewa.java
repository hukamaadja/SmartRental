package com.mycompany.smartrental.model;

public interface BisaDisewa {
    double hitungBiayaSewa(int durasiHari);

    double hitungDenda(int hariTerlambat);
}
