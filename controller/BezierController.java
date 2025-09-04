package com.madesystems.graficacion2d.controller;

import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.CubicCurve;
import javafx.stage.Stage;

public class BezierController {

    @FXML
    private Pane paneFigura;

    private Group grupoBezier;

    @FXML
    private void onDibujarBezier() {
        paneFigura.getChildren().clear();

        grupoBezier = new Group();

        CubicCurve bezierCurve = new CubicCurve();
        bezierCurve.setStartX(0);
        bezierCurve.setStartY(100);

        bezierCurve.setControlX1(70);
        bezierCurve.setControlY1(0);

        bezierCurve.setControlX2(180);
        bezierCurve.setControlY2(200);

        bezierCurve.setEndX(230);
        bezierCurve.setEndY(100);

        bezierCurve.setStroke(Color.BLUE);
        bezierCurve.setStrokeWidth(3);
        bezierCurve.setFill(Color.TRANSPARENT);

        grupoBezier.getChildren().add(bezierCurve);

        // Puntos visibles
        grupoBezier.getChildren().addAll(
                createPointDot(bezierCurve.getStartX(), bezierCurve.getStartY(), Color.GREEN),
                createPointDot(bezierCurve.getControlX1(), bezierCurve.getControlY1(), Color.RED),
                createPointDot(bezierCurve.getControlX2(), bezierCurve.getControlY2(), Color.RED),
                createPointDot(bezierCurve.getEndX(), bezierCurve.getEndY(), Color.GREEN)
        );

        // Centrar el grupo dentro del pane
        double centerX = (paneFigura.getWidth() - 230) / 2;
        double centerY = (paneFigura.getHeight() - 200) / 2;

        grupoBezier.setLayoutX(centerX);
        grupoBezier.setLayoutY(centerY);

        paneFigura.getChildren().add(grupoBezier);
    }

    private Circle createPointDot(double x, double y, Color color) {
        Circle dot = new Circle(x, y, 5, color);
        dot.setStroke(Color.BLACK);
        dot.setStrokeWidth(1);
        return dot;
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
