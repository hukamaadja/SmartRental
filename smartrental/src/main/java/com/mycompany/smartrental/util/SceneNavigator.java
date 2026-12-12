package com.mycompany.smartrental.util;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;

public class SceneNavigator {

    public static void switchScene(ActionEvent event, String fxmlFileName) {
        try {
            String path = "/fxml/" + fxmlFileName;
            Parent root = FXMLLoader.load(SceneNavigator.class.getResource(path));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root, 960, 620);
            stage.setScene(scene);
            stage.show();
        } catch (IOException | NullPointerException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Navigasi Gagal",
                    "Halaman " + fxmlFileName + " gagal dimuat.");
        }
    }

    public static void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
