package com.madesystems.graficacion2d.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.ComboBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;

public class UsoYCreacionDeFuentesDeTextoController {

    @FXML
    private TextFlow textFlow;

    @FXML
    private ComboBox<String> comboBoxFuentes;

    @FXML
    private ColorPicker colorPickerTexto;

    private final String frase = "Café en mano, códigos y emociones,\ntodo resuelto con brillantes soluciones.";

    @FXML
    private void initialize() {
        comboBoxFuentes.setItems(FXCollections.observableArrayList(Font.getFamilies()));
        comboBoxFuentes.setValue("Arial");

        colorPickerTexto.setValue(Color.BLACK);

        actualizarTexto();

        comboBoxFuentes.setOnAction(e -> actualizarTexto());
        colorPickerTexto.setOnAction(e -> actualizarTexto());
    }

    private void actualizarTexto() {
        textFlow.getChildren().clear();

        String[] lineas = frase.split("\n");
        Color color = colorPickerTexto.getValue();
        String fuente = comboBoxFuentes.getValue();
        int tamaño = 18;

        for (String linea : lineas) {
            Text text = new Text(linea + "\n");
            text.setFill(color);
            text.setFont(Font.font(fuente, tamaño));
            textFlow.getChildren().add(text);
        }

        textFlow.setTextAlignment(TextAlignment.CENTER);
    }

    @FXML
    private void onVolverAlMenu() {
        Stage stage = (Stage) textFlow.getScene().getWindow();
        stage.close();
    }
}
