package com.madesystems.graficacion2d.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.transform.Transform;
import javafx.scene.transform.Translate;
import javafx.stage.Stage;

public class SesgadoController {

    @FXML
    private Pane paneFigura;

    private Rectangle rect;
    private double shearX = 0.0;

    @FXML
    private void onMostrarFigura(ActionEvent event) {
        paneFigura.getChildren().clear();

        double width = 100;
        double height = 100;

        rect = new Rectangle(0, 0, width, height);
        rect.setFill(Color.LIGHTPINK);
        rect.setStroke(Color.BLACK);
        rect.setStrokeWidth(2);

        double centerX = (paneFigura.getWidth() - width) / 2;
        double centerY = (paneFigura.getHeight() - height) / 2;

        rect.setLayoutX(centerX);
        rect.setLayoutY(centerY);

        paneFigura.getChildren().add(rect);
        shearX = 0;
    }

    @FXML
    private void onSesgarFigura(ActionEvent event) {
        if (rect != null) {
            shearX += 0.2;  // Incrementar la cantidad de sesgo cada vez que se presiona

            // Definir transformación de sesgo en X (cizallamiento)
            Transform shearTransform = Transform.shear(shearX, 0);

            rect.getTransforms().clear();
            rect.getTransforms().add(shearTransform);
        }
    }

    @FXML
    private void onVolverAlMenu(ActionEvent event) {
        Stage stage = (Stage) ((javafx.scene.control.Button) event.getSource()).getScene().getWindow();
        stage.close();
    }
}