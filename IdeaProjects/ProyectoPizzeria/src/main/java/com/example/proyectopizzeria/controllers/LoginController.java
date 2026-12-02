package com.example.proyectopizzeria.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {
    public void onEntrarButtonClick(ActionEvent actionEvent) throws IOException {
        cambiarVista(actionEvent, "/com/example/proyectopizzeria/cliente/menu_cliente.fxml",
                500, 350);
    }

    public void onRegistrarseButtonClick(ActionEvent actionEvent) throws IOException {
        cambiarVista(actionEvent, "/com/example/proyectopizzeria/cliente/registro.fxml",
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
