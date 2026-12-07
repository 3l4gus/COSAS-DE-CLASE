package com.example.proyectopizzeria.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import lombok.Getter;

import java.io.IOException;

public class MenuPropietarioController {

    // Referencia a este menú para que las vistas hijas puedan pedirle que cambie el contenido
    @Getter
    private static MenuPropietarioController instancia;

    @FXML
    VBox drawer;

    @FXML
    StackPane contenedorContenido;

    @FXML
    public void initialize(){
        instancia = this;
        drawer.setVisible(false);
        cargarVista("/com/example/proyectopizzeria/propietario/inicio_propietario.fxml");
    }

    public void mostrarDrawer(ActionEvent actionEvent) {
        drawer.setVisible(!drawer.isVisible());
    }

    public void cargarVista(String ruta) {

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
        cargarVista("/com/example/proyectopizzeria/propietario/inicio_propietario.fxml");
    }

    public void irPizzas(ActionEvent actionEvent) {
        cargarVista("/com/example/proyectopizzeria/propietario/gestion_pizzas.fxml");
    }

    public void irClientes(ActionEvent actionEvent) {
        cargarVista("/com/example/proyectopizzeria/propietario/gestion_clientes.fxml");
    }

    public void irTopClientes(ActionEvent actionEvent) {
        cargarVista("/com/example/proyectopizzeria/propietario/top_clientes.fxml");
    }

    public void irPedidos(ActionEvent actionEvent) {
        cargarVista("/com/example/proyectopizzeria/propietario/gestion_pedidos.fxml");
    }

    public void irPerfil(ActionEvent actionEvent) {
        cargarVista("/com/example/proyectopizzeria/ambos/editar_perfil.fxml");
    }

    public void cerrarSesion(ActionEvent actionEvent) throws IOException {
        LoginController.cerrarSesion();
        instancia = null;

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/proyectopizzeria/ambos/login.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 500, 350);

        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();

        stage.setScene(scene);
        stage.show();
    }
}
