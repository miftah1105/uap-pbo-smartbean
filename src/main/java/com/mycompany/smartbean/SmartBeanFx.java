package com.mycompany.smartbean;

import com.mycompany.smartbean.controller.KopiController;
import com.mycompany.smartbean.model.TokoKopi;
import com.mycompany.smartbean.view.DialogHelper;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class SmartBeanFx extends Application {

    @Override
    public void start(Stage stage) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("view/FormKopi.fxml"));
            stage.setScene(new Scene(loader.load(), 480, 660));
            stage.setTitle("SmartBean");

            KopiController controller = loader.getController();
            controller.setToko(new TokoKopi("SmartBean"));

            stage.setOnCloseRequest(event -> {
                if (!DialogHelper.konfirmasi("Keluar", "Yakin ingin menutup SmartBean?")) {
                    event.consume();
                }
            });
            stage.show();
        } catch (Exception e) {
            DialogHelper.tampilkan(Alert.AlertType.ERROR, "Gagal Memuat", "Tampilan tidak dapat dimuat.");
        }
    }
}
