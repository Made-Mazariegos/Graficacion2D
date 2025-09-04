package com.madesystems.graficacion2d.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;

public class RotacionController {

    @FXML
    private Pane paneFigura;

    private Rectangle rect;
    private double angle = 0;  // ángulo de rotación acumulado

    @FXML
    private void onMostrarFigura(ActionEvent event) {
        paneFigura.getChildren().clear();

        double width = 100;
        double height = 100;

        rect = new Rectangle(0, 0, width, height);
        rect.setFill(Color.LIGHTCORAL);
        rect.setStroke(Color.BLACK);
        rect.setStrokeWidth(2);

        double centerX = (paneFigura.getWidth() - width) / 2;
        double centerY = (paneFigura.getHeight() - height) / 2;

        rect.setLayoutX(centerX);
        rect.setLayoutY(centerY);

        paneFigura.getChildren().add(rect);
    }

    @FXML
    private void onRotarFigura(ActionEvent event) {
        if (rect != null) {
            angle = (angle + 15) % 360;  // rotar 15 grados más, max 360

            double pivotX = rect.getLayoutX() + rect.getWidth() / 2;
            double pivotY = rect.getLayoutY() + rect.getHeight() / 2;

            Rotate rotate = new Rotate(angle, pivotX, pivotY);

            rect.getTransforms().clear(); // limpiar rotación anterior
            rect.getTransforms().add(rotate);
        }
    }

    @FXML
    private void onVolverAlMenu(ActionEvent event) {
        Stage stage = (Stage) ((javafx.scene.control.Button) event.getSource()).getScene().getWindow();
        stage.close();
    }
}

