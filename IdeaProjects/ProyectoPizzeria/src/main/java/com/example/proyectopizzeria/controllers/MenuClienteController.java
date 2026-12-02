package com.example.proyectopizzeria.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class MenuClienteController {
    @FXML
    private VBox drawer;

    @FXML
    private StackPane contenedorContenido;

    public void cerrarDrawer(MouseEvent mouseEvent) {
        if (drawer.isVisible()) {

            drawer.setVisible(false);
        }
    }

    // Método que cambia la vista actual por otra que le indicamos en los parámetros
    public void cambiarVista(ActionEvent actionEvent, String fxml, int ancho, int alto) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(fxml));
        Scene scene = new Scene(fxmlLoader.load(), ancho, alto);

        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();

        stage.setScene(scene);
        stage.show();
    }

    public void mostrarDrawer(ActionEvent actionEvent) {
        boolean mostrar = !drawer.isVisible();

        drawer.setVisible(mostrar);
    }
}
