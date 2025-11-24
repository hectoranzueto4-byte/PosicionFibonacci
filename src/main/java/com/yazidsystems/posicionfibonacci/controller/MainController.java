package com.yazidsystems.posicionfibonacci.controller;

import com.yazidsystems.posicionfibonacci.funciones.CalcularValorFibonacci;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private Label lblResultado;

    @FXML
    private TextField txtNumero;

    @FXML
    void OnCalcular(ActionEvent event) {
        CalcularValorFibonacci fibonacci = new CalcularValorFibonacci();
        fibonacci.FibonacciRecursivo(Integer.parseInt(txtNumero.getText()));
        lblResultado.setText(String.valueOf(fibonacci.FibonacciRecursivo(Integer.parseInt(txtNumero.getText()))));
    }

}
