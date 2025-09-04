package com.madesystems.graficacion2d.controller;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.stage.Stage;

public class RepresentacionMatricialController {

    @FXML private Pane paneFigura;

    private Polygon polygon;
    private double[][] matrizTransformacion = identidad();

    private static double[][] identidad() {
        return new double[][] {
                {1,0,0},
                {0,1,0},
                {0,0,1}
        };
    }

    private static double[][] multiplicarMatrices(double[][] A, double[][] B) {
        double[][] C = new double[3][3];
        for(int i=0; i<3; i++)
            for(int j=0; j<3; j++) {
                C[i][j] = 0;
                for(int k=0; k<3; k++)
                    C[i][j] += A[i][k]*B[k][j];
            }
        return C;
    }

    private double[] aplicarMatriz(double[][] M, double[] p) {
        double[] resultado = new double[3];
        for(int i=0; i<3; i++) {
            resultado[i] = 0;
            for(int j=0; j<3; j++) {
                resultado[i] += M[i][j]*p[j];
            }
        }
        return resultado;
    }

    @FXML
    private void onMostrarFigura(ActionEvent event) {
        paneFigura.getChildren().clear();

        polygon = new Polygon();
        polygon.getPoints().addAll(
                0.0, 0.0,
                100.0, 0.0,
                100.0, 100.0,
                0.0, 100.0
        );
        polygon.setFill(Color.LIGHTBLUE);
        polygon.setStroke(Color.BLACK);
        polygon.setStrokeWidth(2);

        polygon.setLayoutX((paneFigura.getWidth() - 100) / 2);
        polygon.setLayoutY((paneFigura.getHeight() - 100) / 2);

        paneFigura.getChildren().add(polygon);

        matrizTransformacion = identidad();
    }

    private void transformarYActualizar(double[][] nuevaMatriz) {
        matrizTransformacion = multiplicarMatrices(nuevaMatriz, matrizTransformacion);

        ObservableList<Double> puntosOriginales = polygon.getPoints();
        ObservableList<Double> puntosTransformados = javafx.collections.FXCollections.observableArrayList();

        for(int i=0; i<puntosOriginales.size(); i+=2) {
            double[] p = {puntosOriginales.get(i), puntosOriginales.get(i+1), 1};
            double[] pt = aplicarMatriz(matrizTransformacion, p);
            puntosTransformados.add(pt[0]);
            puntosTransformados.add(pt[1]);
        }

        polygon.getPoints().setAll(puntosTransformados);
    }

    private double[][] matrizEscalamiento(double sx, double sy) {
        return new double[][] {
                {sx, 0, 0},
                {0, sy, 0},
                {0, 0, 1}
        };
    }

    private double[][] matrizRotacion(double thetaRad) {
        double cos = Math.cos(thetaRad);
        double sin = Math.sin(thetaRad);
        return new double[][] {
                {cos, -sin, 0},
                {sin, cos, 0},
                {0, 0, 1}
        };
    }

    private double[][] matrizSesgado(double shx, double shy) {
        return new double[][] {
                {1, shx, 0},
                {shy, 1, 0},
                {0, 0, 1}
        };
    }

    @FXML
    private void onEscalar(ActionEvent event) {
        transformarYActualizar(matrizEscalamiento(1.2, 1.2));
    }

    @FXML
    private void onRotar(ActionEvent event) {
        transformarYActualizar(matrizRotacion(Math.toRadians(15)));
    }

    @FXML
    private void onSesgar(ActionEvent event) {
        transformarYActualizar(matrizSesgado(0.2, 0));
    }

    @FXML
    private void onVolverAlMenu(ActionEvent event) {
        Stage stage = (Stage) paneFigura.getScene().getWindow();
        stage.close();
    }
}

