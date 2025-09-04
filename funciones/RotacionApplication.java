package com.madesystems.graficacion2d.funciones;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class RotacionApplication extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/com/madesystems/transformacionbidimensional/rotacion-view.fxml"));
        Scene scene = new Scene(root, 400, 300);
        stage.setTitle("Transformación - Rotación");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}



