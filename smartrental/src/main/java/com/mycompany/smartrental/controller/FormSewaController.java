package com.mycompany.smartrental.controller;

import com.mycompany.smartrental.model.*;
import com.mycompany.smartrental.service.DataStore;
import com.mycompany.smartrental.service.SessionManager;
import com.mycompany.smartrental.util.SceneNavigator;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.time.LocalDate;

public class FormSewaController {
    @FXML private ComboBox<Pelanggan> cbPelanggan;
    @FXML private ComboBox<ItemSewa> cbItemTersedia;
    @FXML private Label lblInfoItem, lblTotalEstimasi;
    @FXML private DatePicker dpTanggalSewa;
    @FXML private TextField txtDurasi;

    @FXML
    public void initialize() {
        for (User u : DataStore.getDaftarUser()) {
            if (u instanceof Pelanggan p) cbPelanggan.getItems().add(p);
        }
        if (SessionManager.getCurrentUser() instanceof Pelanggan loggedPelanggan) {
            cbPelanggan.setValue(loggedPelanggan);
            cbPelanggan.setDisable(true);
        }
        for (ItemSewa item : DataStore.getDaftarItem()) {
            if (item.isTersedia()) cbItemTersedia.getItems().add(item);
        }
        cbItemTersedia.valueProperty().addListener((obs, o, n) -> {
            lblInfoItem.setText(n != null ? "Spesifikasi: " + n.getInfoSpesifik() : "Spesifikasi: -");
        });
        dpTanggalSewa.setValue(LocalDate.now());
    }

    @FXML
    private void handleHitungEstimasi() {
        ItemSewa item = cbItemTersedia.getValue();
        if (item == null) {
            SceneNavigator.showAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih unit terlebih dahulu.");
            return;
        }
        try {
            int durasi = Integer.parseInt(txtDurasi.getText().trim());
            if (durasi <= 0) throw new NumberFormatException();
            double estimasi = item.hitungBiayaSewa(durasi); // Polymorphism
            lblTotalEstimasi.setText(String.format("Estimasi Total Biaya: Rp %,.0f", estimasi));
        } catch (NumberFormatException e) {
            SceneNavigator.showAlert(Alert.AlertType.WARNING, "Input Tidak Valid", "Durasihariharusberupaangka>0");
        }
    }

    @FXML
    private void handleSimpanSewa() {
        Pelanggan penyewa = cbPelanggan.getValue();
        ItemSewa item = cbItemTersedia.getValue();
        LocalDate tanggal = dpTanggalSewa.getValue();

        if (penyewa == null || item == null || tanggal == null) {
            SceneNavigator.showAlert(Alert.AlertType.WARNING, "Data Belum Lengkap",
                    "Pilih penyewa, unit, dan tanggal mulai sewa.");
            return;
        }

        int durasi;
        try {
            durasi = Integer.parseInt(txtDurasi.getText().trim());
            if (durasi <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            SceneNavigator.showAlert(Alert.AlertType.WARNING, "Input Tidak Valid",
                    "Durasi hari harus berupa angka bulat lebih dari 0.");
            return;
        }

        try {
            // Konstruktor menghitung biaya polimorfik dan mengubah item menjadi tidak tersedia
            TransaksiSewa trx = new TransaksiSewa(
                    DataStore.generateNextTransaksiId(), penyewa, item, tanggal, durasi);
            DataStore.getDaftarTransaksi().add(trx);

            SceneNavigator.showAlert(Alert.AlertType.INFORMATION, "Penyewaan Berhasil",
                    String.format("Transaksi %s dibuat.%nUnit: %s%nJatuh tempo: %s%nTotal biaya: Rp %,.0f",
                            trx.getIdTransaksi(), item.getNamaItem(),
                            trx.getTanggalJatuhTempo(), trx.getTotalBiaya()));

            // Unit yang baru disewa dihapus dari daftar pilihan
            cbItemTersedia.getItems().remove(item);
            cbItemTersedia.setValue(null);
            txtDurasi.clear();
            lblTotalEstimasi.setText("Estimasi Total Biaya: Rp 0");
        } catch (IllegalStateException | IllegalArgumentException e) {
            SceneNavigator.showAlert(Alert.AlertType.ERROR, "Penyewaan Gagal", e.getMessage());
        }
    }

    @FXML
    private void goToKatalog(ActionEvent event) {
        SceneNavigator.switchScene(event, "KatalogView.fxml");
    }
}
