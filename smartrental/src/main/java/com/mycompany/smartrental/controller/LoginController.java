package com.mycompany.smartrental.controller;

import com.mycompany.smartrental.model.Pelanggan;
import com.mycompany.smartrental.model.User;
import com.mycompany.smartrental.service.DataStore;
import com.mycompany.smartrental.service.SessionManager;
import com.mycompany.smartrental.util.SceneNavigator;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML
    private TextField txtLoginUsername;
    @FXML
    private PasswordField txtLoginPassword;
    @FXML
    private Label lblLoginError;

    @FXML
    private TextField txtRegNama;
    @FXML
    private TextField txtRegUsername;
    @FXML
    private PasswordField txtRegPassword;
    @FXML
    private TextField txtRegTelepon;
    @FXML
    private TextField txtRegIdentitas;

    @FXML
    private void handleLogin(ActionEvent event) {
        String username = txtLoginUsername.getText().trim();
        String password = txtLoginPassword.getText();

        if (username.isEmpty() || password.isEmpty()) {
            lblLoginError.setText("Username dan password wajib diisi.");
            return;
        }

        for (User user : DataStore.getDaftarUser()) {
            if (user.getUsername().equalsIgnoreCase(username) && user.validasiPassword(password)) {
                SessionManager.setCurrentUser(user);
                SceneNavigator.switchScene(event, "KatalogView.fxml");
                return;
            }
        }

        lblLoginError.setText("Username atau password salah.");
    }

    @FXML
    private void handleRegister(ActionEvent event) {
        String nama = txtRegNama.getText().trim();
        String username = txtRegUsername.getText().trim();
        String password = txtRegPassword.getText();
        String telepon = txtRegTelepon.getText().trim();
        String identitas = txtRegIdentitas.getText().trim();

        if (nama.isEmpty() || username.isEmpty() || password.isEmpty() || telepon.isEmpty() || identitas.isEmpty()) {
            SceneNavigator.showAlert(Alert.AlertType.WARNING, "Data Belum Lengkap",
                    "Harap isi seluruh kolom pendaftaran pelanggan.");
            return;
        }

        boolean usernameTerpakai = DataStore.getDaftarUser().stream()
                .anyMatch(u -> u.getUsername().equalsIgnoreCase(username));
        if (usernameTerpakai) {
            SceneNavigator.showAlert(Alert.AlertType.WARNING, "Username Terpakai",
                    "Username sudah digunakan, silakan pilih username lain.");
            return;
        }

        String newId = String.format("USR-%02d", DataStore.getDaftarUser().size() + 1);
        Pelanggan pelangganBaru = new Pelanggan(newId, username, password, nama, telepon, identitas);

        DataStore.getDaftarUser().add(pelangganBaru);
        SessionManager.setCurrentUser(pelangganBaru);

        SceneNavigator.showAlert(Alert.AlertType.INFORMATION, "Registrasi Berhasil",
                "Selamat datang, " + nama + "!");
        SceneNavigator.switchScene(event, "KatalogView.fxml");
    }
}
