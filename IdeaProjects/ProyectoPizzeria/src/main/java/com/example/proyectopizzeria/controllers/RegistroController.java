package com.example.proyectopizzeria.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.awt.*;
import java.io.IOException;

public class RegistroController {
    @FXML
    TextField txtNombre, txtUsuario, txtEmail, txtContrasena, txtConfirmarContrasena;

    public void onRegistrarseButtonClick(ActionEvent actionEvent) throws IOException {
        cambiarVista(actionEvent, "/com/example/proyectopizzeria/ambos/login.fxml",
                500, 350);
    }

    public void onVolverButtonClick(ActionEvent actionEvent) throws IOException {
        cambiarVista(actionEvent, "/com/example/proyectopizzeria/ambos/login.fxml",
                500, 350);
    }

    // Método que cambia la vista actual por otra que le indicamos en los parámetros
    public void cambiarVista(ActionEvent actionEvent, String fxml, int ancho, int alto) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(fxml));
        Scene scene = new Scene(fxmlLoader.load(), ancho, alto);

        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();

        stage.setScene(scene);
        stage.show();
    }
}
