package com.example.proyectopizzeria.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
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

    @FXML
    public void initialize(){
        drawer.setVisible(false);
    }

    public void mostrarDrawer(ActionEvent actionEvent) {
        boolean mostrar = !drawer.isVisible();

        drawer.setVisible(mostrar);
    }

    public void cerrarDrawer(MouseEvent mouseEvent) {
        if (drawer.isVisible()) {

            drawer.setVisible(false);
        }
    }

    private void cargarVista(String ruta) {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(ruta));
            Parent vista = loader.load();

            contenedorContenido.getChildren().clear();

            contenedorContenido.getChildren().add(vista);
        } catch (IOException e) {
        }

    }
}
