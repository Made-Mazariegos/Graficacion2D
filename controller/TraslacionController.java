package com.madesystems.graficacion2d.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.transform.Translate;
import javafx.stage.Stage;

public class TraslacionController {

    @FXML
    private Pane paneFigura;

    private Rectangle rect;
    private double translateX = 5;
    private double translateY = 5;

    @FXML
    private void onMostrarFigura(ActionEvent event) {
        paneFigura.getChildren().clear();

        double width = 100;
        double height = 100;

        rect = new Rectangle(0, 0, width, height);
        rect.setFill(Color.LIGHTGREEN);
        rect.setStroke(Color.BLACK);
        rect.setStrokeWidth(2);

        rect.setLayoutX(10); // Ubicar en esquina superior izquierda
        rect.setLayoutY(10);

        paneFigura.getChildren().add(rect);
    }

    @FXML
    private void onTrasladarFigura(ActionEvent event) {
        if (rect != null) {
            double maxX = paneFigura.getWidth() - rect.getWidth();
            double maxY = paneFigura.getHeight() - rect.getHeight();

            // Incrementos menores para movimiento suave
            translateX = Math.min(translateX + 5, maxX);
            translateY = Math.min(translateY + 5, maxY);

            Translate translate = new Translate(translateX, translateY);
            rect.getTransforms().clear();
            rect.getTransforms().add(translate);
        }
    }

    @FXML
    private void onVolverAlMenu(ActionEvent event) {
        Stage stage = (Stage) ((javafx.scene.control.Button) event.getSource()).getScene().getWindow();
        stage.close();
    }
}
