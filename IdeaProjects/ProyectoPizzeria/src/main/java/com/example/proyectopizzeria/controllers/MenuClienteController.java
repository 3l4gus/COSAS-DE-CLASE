package com.example.proyectopizzeria.controllers;

import com.example.proyectopizzeria.util.SesionUsuario;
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
        cargarVista("/com/example/proyectopizzeria/cliente/inicio_cliente.fxml");
    }

    public void mostrarDrawer(ActionEvent actionEvent) {
        drawer.setVisible(!drawer.isVisible());
    }

    private void cargarVista(String ruta) {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(ruta));
            Parent vista = loader.load();

            contenedorContenido.getChildren().clear();
            contenedorContenido.getChildren().add(vista);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public void irInicio(ActionEvent actionEvent) {
        cargarVista("/com/example/proyectopizzeria/cliente/inicio_cliente.fxml");
    }

    public void irCarta(ActionEvent actionEvent) {
        cargarVista("/com/example/proyectopizzeria/cliente/carta_pizzas.fxml");
    }

    public void irPedidos(ActionEvent actionEvent) {
        cargarVista("/com/example/proyectopizzeria/cliente/pedidos_realizados.fxml");
    }

    public void irPerfil(ActionEvent actionEvent) {
        cargarVista("/com/example/proyectopizzeria/ambos/editar_perfil.fxml");
    }

    public void cerrarSesion(ActionEvent actionEvent) throws IOException {
        SesionUsuario.cerrarSesion();

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/proyectopizzeria/ambos/login.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 500, 350);

        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();

        stage.setScene(scene);
        stage.show();
    }
}
