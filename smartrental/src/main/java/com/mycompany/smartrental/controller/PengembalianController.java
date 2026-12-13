package com.mycompany.smartrental.controller;

import com.mycompany.smartrental.model.TransaksiSewa;
import com.mycompany.smartrental.service.DataStore;
import com.mycompany.smartrental.util.SceneNavigator;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.time.LocalDate;

public class PengembalianController {
    @FXML private TableView<TransaksiSewa> tblAktif;
    @FXML private TableColumn<TransaksiSewa, String> colIdTrx, colPenyewa, colUnit, colJatuhTempo, colBiayaAwal;
    @FXML private DatePicker dpTanggalKembali;
    @FXML private Label lblInfoDenda;
    private FilteredList<TransaksiSewa> transaksiAktif;

    @FXML
    public void initialize() {
        colIdTrx.setCellValueFactory(new PropertyValueFactory<>("idTransaksi"));
        colPenyewa.setCellValueFactory(new PropertyValueFactory<>("namaPenyewa"));
        colUnit.setCellValueFactory(new PropertyValueFactory<>("namaItemSewa"));
        colJatuhTempo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTanggalJatuhTempo().toString()));
        colBiayaAwal.setCellValueFactory(c -> new SimpleStringProperty(String.format("Rp %,.0f", c.getValue().getTotalBiaya())));
        transaksiAktif = new FilteredList<>(DataStore.getDaftarTransaksi(), t -> "AKTIF".equals(t.getStatus()));
        tblAktif.setItems(transaksiAktif);
        dpTanggalKembali.setValue(LocalDate.now());
    }

     @FXML
    private void handleCekDenda() {
        TransaksiSewa dipilih = tblAktif.getSelectionModel().getSelectedItem();
        if (dipilih == null || dpTanggalKembali.getValue() == null) {
            SceneNavigator.showAlert(Alert.AlertType.WARNING, "Pilih Transaksi", "Pilih baris transaksi aktif pada tabel.");
            return;
        }
        double denda = dipilih.estimasiDenda(dpTanggalKembali.getValue());
        double totalAkhir = dipilih.getTotalBiaya() + denda;
        lblInfoDenda.setText(String.format("Denda: Rp %,.0f | Total Akhir: Rp %,.0f", denda, totalAkhir));
    }

        @FXML
    private void handleProsesKembali() {
        TransaksiSewa dipilih = tblAktif.getSelectionModel().getSelectedItem();
        if (dipilih == null || dpTanggalKembali.getValue() == null) {
            SceneNavigator.showAlert(Alert.AlertType.WARNING, "Pilih Transaksi",
                    "Pilih transaksi aktif dan tanggal kembali terlebih dahulu.");
            return;
        }

        LocalDate tanggalKembali = dpTanggalKembali.getValue();
        if (tanggalKembali.isBefore(dipilih.getTanggalSewa())) {
            SceneNavigator.showAlert(Alert.AlertType.WARNING, "Tanggal Tidak Valid",
                    "Tanggal kembali tidak boleh sebelum tanggal mulai sewa (" + dipilih.getTanggalSewa() + ").");
            return;
        }

        double denda = dipilih.prosesPengembalian(tanggalKembali);

        SceneNavigator.showAlert(Alert.AlertType.INFORMATION, "Pengembalian Selesai",
                String.format("Transaksi %s selesai.%nBiaya sewa: Rp %,.0f%nDenda: Rp %,.0f%nTotal akhir: Rp %,.0f",
                        dipilih.getIdTransaksi(), dipilih.getTotalBiaya(), denda, dipilih.getTotalAkhir()));

        transaksiAktif.setPredicate(t -> "AKTIF".equals(t.getStatus()));
        tblAktif.getSelectionModel().clearSelection();
        lblInfoDenda.setText("Denda: Rp 0 | Total Akhir: Rp 0");
    }

    @FXML
    private void goToKatalog(ActionEvent event) {
        SceneNavigator.switchScene(event, "KatalogView.fxml");
    }
}
