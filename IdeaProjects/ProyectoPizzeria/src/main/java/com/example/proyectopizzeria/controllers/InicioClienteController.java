package com.example.proyectopizzeria.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class InicioClienteController {
    @FXML
    Label lblBienvenida;

    // Método que se ejecuta al cargar la vista
    @FXML
    public void initialize(){

        // Mostramos el nombre del cliente que ha iniciado sesión
        lblBienvenida.setText("¡Bienvenido/a, " + LoginController.getUsuarioActual().getNombre() + "!");
    }

    // Método que se ejecuta al hacer click en el botón de nuestra carta
    public void onNuestraCartaButtonClick(ActionEvent actionEvent) {

        // Pedimos al menú que cambie el contenido por la carta de pizzas
        MenuClienteController.getInstancia().cargarVista("/com/example/proyectopizzeria/cliente/carta_pizzas.fxml");
    }

    // Método que se ejecuta al hacer click en el botón de mis pedidos
    public void onMisPedidosButtonClick(ActionEvent actionEvent) {
        MenuClienteController.getInstancia().cargarVista("/com/example/proyectopizzeria/cliente/pedidos_realizados.fxml");
    }

    // Método que se ejecuta al hacer click en el botón de mi perfil
    public void onMiPerfilButtonClick(ActionEvent actionEvent) {
        MenuClienteController.getInstancia().cargarVista("/com/example/proyectopizzeria/ambos/editar_perfil.fxml");
    }
}