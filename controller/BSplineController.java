package com.madesystems.graficacion2d.controller;

import javafx.fxml.FXML;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Polyline;
import javafx.scene.Group;
import javafx.stage.Stage;

public class BSplineController {

    @FXML
    private Pane paneFigura;

    private Group grupoSpline;

    // Puntos de control B-spline (Ejemplo manual simple)
    private double[][] puntosControl = {
            {10, 150},
            {80, 20},
            {150, 200},
            {220, 30},
            {280, 150},
            {350, 80}
    };

    @FXML
    private void onDibujarBSpline() {
        paneFigura.getChildren().clear();

        grupoSpline = new Group();

        // Dibujar puntos de control
        for (double[] punto : puntosControl) {
            Circle c = new Circle(punto[0], punto[1], 5, Color.RED);
            c.setStroke(Color.BLACK);
            grupoSpline.getChildren().add(c);
        }

        // Construcción simple de polilínea B-spline suavizada aproximada:
        // Para simplicidad, usamos los puntos de control directamente en polilínea.
        Polyline spline = new Polyline();
        for (double[] punto : puntosControl) {
            spline.getPoints().addAll(punto[0], punto[1]);
        }
        spline.setStroke(Color.BLUE);
        spline.setStrokeWidth(3);
        spline.setSmooth(true);

        grupoSpline.getChildren().add(spline);

        // Centrar el grupo dentro del pane (aproximadamente)
        double centerX = (paneFigura.getWidth() - 360) / 2;
        double centerY = (paneFigura.getHeight() - 220) / 2;

        grupoSpline.setLayoutX(centerX);
        grupoSpline.setLayoutY(centerY);

        paneFigura.getChildren().add(grupoSpline);
    }

    @FXML
    private void onLimpiar() {
        paneFigura.getChildren().clear();
    }

    @FXML
    private void onVolverAlMenu() {
        Stage stage = (Stage) paneFigura.getScene().getWindow();
        stage.close();
    }
}
