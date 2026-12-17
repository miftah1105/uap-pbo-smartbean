package com.mycompany.smartbean.view;

import java.util.Optional;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextInputDialog;

public class DialogHelper {

    public static void tampilkan(Alert.AlertType tipe, String judul, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    public static boolean konfirmasi(String judul, String pesan) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        Optional<ButtonType> hasil = alert.showAndWait();
        return hasil.isPresent() && hasil.get() == ButtonType.OK;
    }

    public static Optional<String> mintaTeks(String judul, String pesan, String awal) {
        TextInputDialog dialog = new TextInputDialog(awal);
        dialog.setTitle(judul);
        dialog.setHeaderText(null);
        dialog.setContentText(pesan);
        return dialog.showAndWait();
    }
}
