package com.mycompany.smartrental.controller;

import com.mycompany.smartrental.model.*;
import com.mycompany.smartrental.service.DataStore;
import com.mycompany.smartrental.util.SceneNavigator;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class KelolaItemController {
    @FXML private ComboBox<String> cbJenisUnit;
    @FXML private TextField txtNamaUnit, txtHargaHari, txtAtribut1, txtAtribut2;
    @FXML private Label lblAtribut1, lblAtribut2;
    @FXML private TableView<ItemSewa> tblUnit;
    @FXML private TableColumn<ItemSewa, String> colId, colJenis, colNama, colInfo, colHarga;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("idItem"));
        colJenis.setCellValueFactory(new PropertyValueFactory<>("jenisItem"));
        colNama.setCellValueFactory(new PropertyValueFactory<>("namaItem"));
        colInfo.setCellValueFactory(new PropertyValueFactory<>("infoSpesifik"));
        colHarga.setCellValueFactory(c -> new SimpleStringProperty(
                String.format("Rp %,.0f", c.getValue().getHargaPerHari())));
        tblUnit.setItems(DataStore.getDaftarItem());

        cbJenisUnit.getItems().addAll("Mobil", "Motor", "Alat Camping");
        cbJenisUnit.setValue("Mobil");
        cbJenisUnit.valueProperty().addListener((obs, lama, jenis) -> {
            if ("Mobil".equals(jenis)) {
                lblAtribut1.setText("Kapasitas Kursi (angka)");
                lblAtribut2.setText("Lepas Kunci (true/false)");
            } else if ("Motor".equals(jenis)) {
                lblAtribut1.setText("Kapasitas Mesin CC (angka)");
                lblAtribut2.setText("Jumlah Helm (angka)");
            } else {
                lblAtribut1.setText("Kategori Alat (Tenda/Tas/dll)");
                lblAtribut2.setText("Berat Kg (desimal)");
            }
        });
    }

    @FXML
    private void handleTambahUnit() {
        String nama = txtNamaUnit.getText().trim();
        String atribut1 = txtAtribut1.getText().trim();
        String atribut2 = txtAtribut2.getText().trim();
        if (nama.isEmpty() || atribut1.isEmpty() || atribut2.isEmpty()) {
            peringatan("Semua kolom wajib diisi.");
            return;
        }
        try {
            double harga = Double.parseDouble(txtHargaHari.getText().trim());
            String id = DataStore.generateNextItemId();
            String jenis = cbJenisUnit.getValue();
            ItemSewa baru;
            if ("Mobil".equals(jenis)) {
                if (!atribut2.equalsIgnoreCase("true") && !atribut2.equalsIgnoreCase("false")) {
                    peringatan("Lepas Kunci harus diisi true atau false.");
                    return;
                }
                baru = new Mobil(id, nama, harga, Integer.parseInt(atribut1), Boolean.parseBoolean(atribut2));
            } else if ("Motor".equals(jenis)) {
                baru = new Motor(id, nama, harga, Integer.parseInt(atribut1), Integer.parseInt(atribut2));
            } else {
                baru = new AlatCamping(id, nama, harga, atribut1, Double.parseDouble(atribut2));
            }
            DataStore.getDaftarItem().add(baru);
            txtNamaUnit.clear();
            txtHargaHari.clear();
            txtAtribut1.clear();
            txtAtribut2.clear();
        } catch (NumberFormatException e) {
            peringatan("Tarif dan atribut angka harus berupa angka yang benar.");
        } catch (IllegalArgumentException e) {
            peringatan(e.getMessage());
        }
    }

    @FXML
    private void handleUbahHarga() {
        ItemSewa dipilih = tblUnit.getSelectionModel().getSelectedItem();
        if (dipilih == null) {
            peringatan("Pilih unit pada tabel.");
            return;
        }
        try {
            dipilih.setHargaPerHari(Double.parseDouble(txtHargaHari.getText().trim()));
            tblUnit.refresh();
            txtHargaHari.clear();
        } catch (NumberFormatException e) {
            peringatan("Isi kolom Tarif dengan angka.");
        } catch (IllegalArgumentException e) {
            peringatan(e.getMessage());
        }
    }

    @FXML
    private void handleHapusUnit() {
        ItemSewa dipilih = tblUnit.getSelectionModel().getSelectedItem();
        if (dipilih == null) {
            peringatan("Pilih unit pada tabel.");
            return;
        }
        if (!dipilih.isTersedia()) {
            peringatan("Unit sedang disewa, tidak bisa dihapus.");
            return;
        }
        DataStore.getDaftarItem().remove(dipilih);
    }

    @FXML
    private void goToKatalog(ActionEvent event) {
        SceneNavigator.switchScene(event, "KatalogView.fxml");
    }

    private void peringatan(String pesan) {
        SceneNavigator.showAlert(Alert.AlertType.WARNING, "Peringatan", pesan);
    }
}
