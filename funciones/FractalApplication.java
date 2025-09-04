package com.madesystems.graficacion2d.funciones;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class FractalApplication extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/com/madesystems/fractales/fractal-view.fxml"));
        Scene scene = new Scene(root, 650, 650);
        stage.setTitle("Fractal - Árbol recursivo");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
