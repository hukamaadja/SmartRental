package com.mycompany.smartrental.controller;

import com.mycompany.smartrental.model.ItemSewa;
import com.mycompany.smartrental.model.User;
import com.mycompany.smartrental.service.DataStore;
import com.mycompany.smartrental.service.SessionManager;
import com.mycompany.smartrental.util.SceneNavigator;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class KatalogController {

    @FXML
    private Label lblUserInfo;
    @FXML
    private Label lblRingkasan;
    @FXML
    private Button btnKelolaItem;
    @FXML
    private Button btnLaporan;

    @FXML
    private TextField txtCari;
    @FXML
    private ComboBox<String> cbFilterJenis;
    @FXML
    private CheckBox chkHanyaTersedia;

    @FXML
    private TableView<ItemSewa> tblKatalog;
    @FXML
    private TableColumn<ItemSewa, String> colId;
    @FXML
    private TableColumn<ItemSewa, String> colJenis;
    @FXML
    private TableColumn<ItemSewa, String> colNama;
    @FXML
    private TableColumn<ItemSewa, String> colSpesifikasi;
    @FXML
    private TableColumn<ItemSewa, String> colHarga;
    @FXML
    private TableColumn<ItemSewa, String> colStatus;

    private FilteredList<ItemSewa> filteredData;

    @FXML
    public void initialize() {
        setupUserSession();
        setupTableColumns();
        setupFilters();
    }

    private void setupUserSession() {
        User currentUser = SessionManager.getCurrentUser();
        if (currentUser != null) {
            lblUserInfo.setText("Masuk sebagai: " + currentUser.getNamaLengkap() + " [" + currentUser.getRole() + "]");
        }

        boolean isAdmin = SessionManager.isAdmin();
        btnKelolaItem.setVisible(isAdmin);
        btnKelolaItem.setManaged(isAdmin);
        btnLaporan.setVisible(isAdmin);
        btnLaporan.setManaged(isAdmin);
    }

    private void setupTableColumns() {
        colId.setCellValueFactory(new PropertyValueFactory<>("idItem"));
        colJenis.setCellValueFactory(new PropertyValueFactory<>("jenisItem"));
        colNama.setCellValueFactory(new PropertyValueFactory<>("namaItem"));
        colSpesifikasi.setCellValueFactory(new PropertyValueFactory<>("infoSpesifik"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("statusText"));

        colHarga.setCellValueFactory(cellData -> {
            double harga = cellData.getValue().getHargaPerHari();
            return new SimpleStringProperty(String.format("Rp %,.0f", harga));
        });
    }

    private void setupFilters() {
        cbFilterJenis.getItems().addAll("Semua Kategori", "Mobil", "Motor", "Alat Camping");
        cbFilterJenis.setValue("Semua Kategori");

        filteredData = new FilteredList<>(DataStore.getDaftarItem(), p -> true);
        tblKatalog.setItems(filteredData);

        txtCari.textProperty().addListener((obs, oldVal, newVal) -> terapkanFilter());
        cbFilterJenis.valueProperty().addListener((obs, oldVal, newVal) -> terapkanFilter());
        chkHanyaTersedia.selectedProperty().addListener((obs, oldVal, newVal) -> terapkanFilter());

        updateRingkasan();
    }

    private void terapkanFilter() {
        String keyword = txtCari.getText().toLowerCase().trim();
        String jenisDipilih = cbFilterJenis.getValue();
        boolean hanyaTersedia = chkHanyaTersedia.isSelected();

        filteredData.setPredicate(item -> {
            boolean cocokNama = keyword.isEmpty() || item.getNamaItem().toLowerCase().contains(keyword);
            boolean cocokJenis = "Semua Kategori".equals(jenisDipilih) || item.getJenisItem().equals(jenisDipilih);
            boolean cocokStatus = !hanyaTersedia || item.isTersedia();
            return cocokNama && cocokJenis && cocokStatus;
        });

        updateRingkasan();
    }

    private void updateRingkasan() {
        long tersedia = filteredData.stream().filter(ItemSewa::isTersedia).count();
        lblRingkasan.setText("Menampilkan " + filteredData.size() + " unit (" + tersedia + " tersedia untuk disewa)");
    }

    @FXML
    private void handleLogout(ActionEvent event) {
        SessionManager.logout();
        SceneNavigator.switchScene(event, "LoginView.fxml");
    }

    @FXML
    private void goToFormSewa(ActionEvent event) {
        SceneNavigator.switchScene(event, "FormSewaView.fxml");
    }

    @FXML
    private void goToPengembalian(ActionEvent event) {
        SceneNavigator.switchScene(event, "PengembalianView.fxml");
    }

    @FXML
    private void goToKelolaItem(ActionEvent event) {
        SceneNavigator.switchScene(event, "KelolaItemView.fxml");
    }

    @FXML
    private void goToLaporan(ActionEvent event) {
        SceneNavigator.switchScene(event, "LaporanView.fxml");
    }
}
