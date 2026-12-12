package com.mycompany.smartrental.service;

import com.mycompany.smartrental.model.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.time.LocalDate;

public class DataStore {
    private static final ObservableList<ItemSewa> daftarItem = FXCollections.observableArrayList();
    private static final ObservableList<User> daftarUser = FXCollections.observableArrayList();
    private static final ObservableList<TransaksiSewa> daftarTransaksi = FXCollections.observableArrayList();
    private static boolean initialized = false;

    public static void initDummyData() {
        if (initialized)
            return;

        Admin admin1 = new Admin("USR-01", "admin", "admin123", "Budi Santoso", "ADM-001");
        Pelanggan p1 = new Pelanggan("USR-02", "andi", "12345", "Andi Pratama", "081234567890", "1871010101010001");
        Pelanggan p2 = new Pelanggan("USR-03", "siti", "12345", "Siti Rahmawati", "082298765432", "1871020202020002");
        daftarUser.addAll(admin1, p1, p2);

        Mobil m1 = new Mobil("ITM-01", "Toyota Avanza Veloz", 350000, 7, true);
        Mobil m2 = new Mobil("ITM-02", "Toyota Innova Reborn", 500000, 7, false);
        Motor mt1 = new Motor("ITM-03", "Honda Vario 160", 90000, 160, 2);
        Motor mt2 = new Motor("ITM-04", "Yamaha NMAX 155", 120000, 155, 2);
        AlatCamping ac1 = new AlatCamping("ITM-05", "Tenda Eiger Kapasitas 4P", 65000, "Tenda", 4.2);
        AlatCamping ac2 = new AlatCamping("ITM-06", "Carrier Osprey Atmos 65L", 45000, "Tas Gunung", 2.1);
        daftarItem.addAll(m1, m2, mt1, mt2, ac1, ac2);

        TransaksiSewa trx1 = new TransaksiSewa("TRX-001", p1, mt1, LocalDate.now().minusDays(4), 2);
        TransaksiSewa trx2 = new TransaksiSewa("TRX-002", p2, ac1, LocalDate.now().minusDays(5), 3);
        trx2.prosesPengembalian(LocalDate.now().minusDays(2));

        daftarTransaksi.addAll(trx1, trx2);
        initialized = true;
    }

    public static ObservableList<ItemSewa> getDaftarItem() {
        initDummyData();
        return daftarItem;
    }

    public static ObservableList<User> getDaftarUser() {
        initDummyData();
        return daftarUser;
    }

    public static ObservableList<TransaksiSewa> getDaftarTransaksi() {
        initDummyData();
        return daftarTransaksi;
    }

    public static String generateNextItemId() {
        int maxId = 0;
        for (ItemSewa item : getDaftarItem()) {
            try {
                int num = Integer.parseInt(item.getIdItem().replace("ITM-", ""));
                if (num > maxId)
                    maxId = num;
            } catch (NumberFormatException ignored) {
            }
        }
        return String.format("ITM-%02d", maxId + 1);
    }

    public static String generateNextTransaksiId() {
        return String.format("TRX-%03d", getDaftarTransaksi().size() + 1);
    }
}
