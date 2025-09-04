package com.madesystems.graficacion2d;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApplication extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Carga la interfaz inicial del menú principal desde recursos
        Parent root = FXMLLoader.load(getClass().getResource("/com/madesystems/graficacion2d/main-view.fxml"));

        // Configura el título de la ventana principal
        primaryStage.setTitle("Menú Principal - Graficación 2D");

        // Asigna la escena (interfaz) a la ventana principal
        primaryStage.setScene(new Scene(root));

        // Muestra la ventana principal
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args); // Arranca la aplicación JavaFX
    }
}


