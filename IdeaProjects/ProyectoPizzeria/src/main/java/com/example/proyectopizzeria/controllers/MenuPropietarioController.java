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

    // Método que se ejecuta al cargar la vista
    @FXML
    public void initialize(){

        // Guardamos este menú en la referencia, ocultamos el drawer y mostramos la vista de inicio
        instancia = this;
        drawer.setVisible(false);
        cargarVista("/com/example/proyectopizzeria/propietario/inicio_propietario.fxml");
    }

    // Método que muestra el drawer si estaba oculto y lo oculta si estaba visible
    public void mostrarDrawer(ActionEvent actionEvent) {
        drawer.setVisible(!drawer.isVisible());
    }

    // Método que cambia el contenido del menú por la vista que le indicamos en la ruta
    public void cargarVista(String ruta) {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(ruta));
            Parent vista = loader.load();

            // Quitamos la vista anterior y añadimos la nueva
            contenedorContenido.getChildren().clear();
            contenedorContenido.getChildren().add(vista);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    // Método que se ejecuta al hacer click en el botón de inicio del drawer
    public void irInicio(ActionEvent actionEvent) {
        cargarVista("/com/example/proyectopizzeria/propietario/inicio_propietario.fxml");
    }

    // Método que se ejecuta al hacer click en el botón de pizzas del drawer
    public void irPizzas(ActionEvent actionEvent) {
        cargarVista("/com/example/proyectopizzeria/propietario/gestion_pizzas.fxml");
    }

    // Método que se ejecuta al hacer click en el botón de clientes del drawer
    public void irClientes(ActionEvent actionEvent) {
        cargarVista("/com/example/proyectopizzeria/propietario/gestion_clientes.fxml");
    }

    // Método que se ejecuta al hacer click en el botón de top clientes del drawer
    public void irTopClientes(ActionEvent actionEvent) {
        cargarVista("/com/example/proyectopizzeria/propietario/top_clientes.fxml");
    }

    // Método que se ejecuta al hacer click en el botón de pedidos del drawer
    public void irPedidos(ActionEvent actionEvent) {
        cargarVista("/com/example/proyectopizzeria/propietario/gestion_pedidos.fxml");
    }

    // Método que se ejecuta al hacer click en el botón de perfil del drawer
    public void irPerfil(ActionEvent actionEvent) {
        cargarVista("/com/example/proyectopizzeria/ambos/editar_perfil.fxml");
    }

    // Método que se ejecuta al hacer click en el botón de cerrar sesión del drawer
    public void cerrarSesion(ActionEvent actionEvent) throws IOException {

        // Borramos el usuario que había iniciado sesión y la referencia a este menú
        LoginController.cerrarSesion();
        instancia = null;

        // Volvemos a la ventana de login
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/proyectopizzeria/ambos/login.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 500, 350);

        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();

        stage.setScene(scene);
        stage.show();
    }
}