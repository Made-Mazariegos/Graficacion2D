package com.madesystems.graficacion2d.controller;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.transform.Scale;
import javafx.stage.Stage;

public class EscalamientoController {

    @FXML
    private Pane paneFigura;

    private Rectangle rect;   // Guardar la figura para aplicar transformación luego

    @FXML
    private void onMostrarFigura(ActionEvent event) {
        paneFigura.getChildren().clear();

        double width = 100;
        double height = 100;

        // Crear el rectángulo en 0,0
        rect = new Rectangle(0, 0, width, height);
        rect.setFill(Color.LIGHTBLUE);
        rect.setStroke(Color.BLACK);
        rect.setStrokeWidth(2);

        // Calcular centro del pane para ubicar el rectangulo centrado
        double centerX = (paneFigura.getWidth() - width) / 2;
        double centerY = (paneFigura.getHeight() - height) / 2;

        // Ubicar el rectángulo para que quede centrado en el Pane
        rect.setLayoutX(centerX);
        rect.setLayoutY(centerY);

        paneFigura.getChildren().add(rect);
    }

    @FXML
    private void onEscalarFigura(ActionEvent event) {
        if (rect != null) {
            double pivotX = rect.getX() + rect.getWidth() / 2;
            double pivotY = rect.getY() + rect.getHeight() / 2;

            Scale scale = new Scale(2.0, 1.5, pivotX, pivotY);
            rect.getTransforms().add(scale);
        }
    }

    @FXML
    private void onVolverAlMenu(ActionEvent event){
        Stage stage = (Stage) ((javafx.scene.control.Button) event.getSource()).getScene().getWindow();
        stage.close();
    }
}


