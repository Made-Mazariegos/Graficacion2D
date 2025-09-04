package com.madesystems.graficacion2d.funciones;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApplication extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        // Cargar el archivo FXML de la interfaz
        Parent root = FXMLLoader.load(getClass().getResource("/com/madesystems/representacionmatricialtransformaciones/matriz-transformaciones-view.fxml"));

        // Crear la escena con el contenido cargado del FXML, tamaño ancho x alto
        Scene scene = new Scene(root, 600, 400);

        // Configurar el escenario principal
        stage.setTitle("Representación Matricial de Transformaciones");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}



