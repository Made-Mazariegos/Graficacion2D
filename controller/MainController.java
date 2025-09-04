package com.madesystems.graficacion2d.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainController {

    @FXML
    private void abrirTraslacion(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/com/madesystems/graficacion2d/traslacion-view.fxml"));
        Stage stage = new Stage();
        stage.setTitle("Traslación");
        stage.setScene(new Scene(root));
        stage.show();
    }

    @FXML
    private void abrirEscalamiento(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/com/madesystems/graficacion2d/escalamiento-view.fxml"));
        Stage stage = new Stage();
        stage.setTitle("Escalamiento");
        stage.setScene(new Scene(root));
        stage.show();
    }
    @FXML
    private void abrirRotacion(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/com/madesystems/graficacion2d/rotacion-view.fxml"));
        Stage stage = new Stage();
        stage.setTitle("Rotación");
        stage.setScene(new Scene(root));
        stage.show();
    }
    @FXML
    private void abrirSesgado(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/com/madesystems/graficacion2d/sesgado-view.fxml"));
        Stage stage = new Stage();
        stage.setTitle("Sesgado");
        stage.setScene(new Scene(root));
        stage.show();
    }
    @FXML
    private void abrirRepresentacionMatricial(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/com/madesystems/graficacion2d/representacionmatricial-view.fxml"));
        Stage stage = new Stage();
        stage.setTitle("Representación Matricial");
        stage.setScene(new Scene(root));
        stage.show();
    }
    @FXML
    private void abrirBezier(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/com/madesystems/graficacion2d/bezier-view.fxml"));
        Stage stage = new Stage();
        stage.setTitle("Bézier");
        stage.setScene(new Scene(root));
        stage.show();
    }
    @FXML
    private void abrirBSpline(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/com/madesystems/graficacion2d/bspline-view.fxml"));
        Stage stage = new Stage();
        stage.setTitle("B-Spline");
        stage.setScene(new Scene(root));
        stage.show();
    }
    @FXML
    private void abrirFractales(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/com/madesystems/graficacion2d/fractales-view.fxml"));
        Stage stage = new Stage();
        stage.setTitle("Fractales");
        stage.setScene(new Scene(root));
        stage.show();
    }
    @FXML
    private void abrirUsoYCreacionDeFuentesDeTexto(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/com/madesystems/graficacion2d/usoycreaciondefuentesdetexto-view.fxml"));
        Stage stage = new Stage();
        stage.setTitle("Uso y Creación de Fuentes de Texto");
        stage.setScene(new Scene(root));
        stage.show();
    }
}
