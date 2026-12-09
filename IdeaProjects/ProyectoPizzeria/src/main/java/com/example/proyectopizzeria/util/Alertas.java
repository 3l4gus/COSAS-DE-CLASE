package com.example.proyectopizzeria.util;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

import java.util.Optional;

public class Alertas {

    // Método que muestra una ventana emergente con el tipo, título y
    // mensaje indicados, y espera a que el usuario la cierre
    public static void mostrar(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    // Método que muestra una ventana de confirmación con los botones Aceptar y Cancelar.
    // Devuelve true si el usuario pulsa Aceptar, y false si pulsa Cancelar o cierra la ventana
    public static boolean confirmar(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(titulo);
        alert.setContentText(mensaje);
        Optional<ButtonType> resultado = alert.showAndWait();
        return resultado.isPresent() && resultado.get() == ButtonType.OK;
    }
}