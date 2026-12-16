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

public class LaporanController {
    @FXML private ComboBox<String> cbStatusFilter;
    @FXML private TableView<TransaksiSewa> tblLaporan;
    @FXML private TableColumn<TransaksiSewa, String> colId, colPenyewa, colItem,
            colBiaya, colDenda, colTotal, colStatus;
    @FXML private Label lblRekapKeuangan;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("idTransaksi"));
        colPenyewa.setCellValueFactory(new PropertyValueFactory<>("namaPenyewa"));
        colItem.setCellValueFactory(new PropertyValueFactory<>("namaItemSewa"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colBiaya.setCellValueFactory(c -> rupiah(c.getValue().getTotalBiaya()));
        colDenda.setCellValueFactory(c -> rupiah(c.getValue().getDenda()));
        colTotal.setCellValueFactory(c -> rupiah(c.getValue().getTotalAkhir()));

        FilteredList<TransaksiSewa> filtered =
                new FilteredList<>(DataStore.getDaftarTransaksi(), t -> true);
        tblLaporan.setItems(filtered);

        cbStatusFilter.getItems().addAll("Semua", "AKTIF", "SELESAI");
        cbStatusFilter.setValue("Semua");
        cbStatusFilter.valueProperty().addListener((obs, lama, status) -> {
            filtered.setPredicate(t -> "Semua".equals(status) || t.getStatus().equals(status));
            hitungRekap(filtered);
        });
        hitungRekap(filtered);
    }

    private SimpleStringProperty rupiah(double nilai) {
        return new SimpleStringProperty(String.format("Rp %,.0f", nilai));
    }

    private void hitungRekap(FilteredList<TransaksiSewa> list) {
        double pendapatan = list.stream().mapToDouble(TransaksiSewa::getTotalAkhir).sum();
        double denda = list.stream().mapToDouble(TransaksiSewa::getDenda).sum();
        lblRekapKeuangan.setText(String.format(
                "Total Pendapatan: Rp %,.0f | Total Denda Terkumpul: Rp %,.0f", pendapatan, denda));
    }

    @FXML
    private void goToKatalog(ActionEvent event) {
        SceneNavigator.switchScene(event, "KatalogView.fxml");
    }
}
