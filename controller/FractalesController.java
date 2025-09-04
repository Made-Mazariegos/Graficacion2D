package com.madesystems.graficacion2d.controller;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class FractalesController {

    @FXML
    private Pane paneFigura;

    @FXML
    private Label labelNivel;

    private Canvas canvas;
    private GraphicsContext gc;

    private int nivel = 0;
    private final int MAX_NIVEL = 8;
    private final int MIN_NIVEL = 0;

    @FXML
    private void initialize() {
        canvas = new Canvas(paneFigura.getPrefWidth(), paneFigura.getPrefHeight());
        paneFigura.getChildren().add(canvas);
        gc = canvas.getGraphicsContext2D();
        limpiarCanvas();
    }

    private void limpiarCanvas() {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
    }

    private void dibujarTriangulo(double x1, double y1, double x2, double y2,
                                  double x3, double y3) {
        gc.setStroke(Color.BLUE);
        gc.strokeLine(x1, y1, x2, y2);
        gc.strokeLine(x2, y2, x3, y3);
        gc.strokeLine(x3, y3, x1, y1);
    }

    private void sierpinski(double x1, double y1, double x2, double y2,
                            double x3, double y3, int nivel) {
        if (nivel == 0) {
            dibujarTriangulo(x1, y1, x2, y2, x3, y3);
        } else {
            double x12 = (x1 + x2) / 2;
            double y12 = (y1 + y2) / 2;

            double x23 = (x2 + x3) / 2;
            double y23 = (y2 + y3) / 2;

            double x31 = (x3 + x1) / 2;
            double y31 = (y3 + y1) / 2;

            sierpinski(x1, y1, x12, y12, x31, y31, nivel - 1);
            sierpinski(x12, y12, x2, y2, x23, y23, nivel - 1);
            sierpinski(x31, y31, x23, y23, x3, y3, nivel - 1);
        }
    }

    private void dibujarFractal() {
        limpiarCanvas();

        double width = canvas.getWidth();
        double height = canvas.getHeight();

        double x1 = width / 2;
        double y1 = 20;

        double x2 = 20;
        double y2 = height - 20;

        double x3 = width - 20;
        double y3 = height - 20;

        sierpinski(x1, y1, x2, y2, x3, y3, nivel);
    }

    @FXML
    private void onAumentarNivel() {
        if (nivel < MAX_NIVEL) {
            nivel++;
            labelNivel.setText("Nivel: " + nivel);
            dibujarFractal();
        }
    }

    @FXML
    private void onDisminuirNivel() {
        if (nivel > MIN_NIVEL) {
            nivel--;
            labelNivel.setText("Nivel: " + nivel);
            dibujarFractal();
        }
    }

    @FXML
    private void onLimpiar() {
        limpiarCanvas();
        labelNivel.setText("Nivel: " + 0);
        nivel = 0;
    }

    @FXML
    private void onVolverAlMenu() {
        Stage stage = (Stage) paneFigura.getScene().getWindow();
        stage.close();
    }
}

