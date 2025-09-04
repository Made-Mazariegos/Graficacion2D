package com.madesystems.graficacion2d.funciones;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import static javafx.application.Application.launch;

public class FuentesTextoApplication extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        // Ruta corregida del FXML dentro de resources
        Parent root = FXMLLoader.load(
                getClass().getResource("/com/madesystems/usoycreaciondefuentesdetexto/fuentes-texto-view.fxml")
        );

        Scene scene = new Scene(root, 600, 400);
        stage.setTitle("Uso y creación de fuentes de texto");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}



