package com.example.proyectopizzeria.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class InicioClienteController {
    @FXML
    Label lblBienvenida;

    @FXML
    public void initialize(){
        lblBienvenida.setText("¡Bienvenido/a, " + LoginController.getUsuarioActual().getNombre() + "!");
    }

    public void onNuestraCartaButtonClick(ActionEvent actionEvent) {
        MenuClienteController.getInstancia().cargarVista("/com/example/proyectopizzeria/cliente/carta_pizzas.fxml");
    }

    public void onMisPedidosButtonClick(ActionEvent actionEvent) {
        MenuClienteController.getInstancia().cargarVista("/com/example/proyectopizzeria/cliente/pedidos_realizados.fxml");
    }

    public void onMiPerfilButtonClick(ActionEvent actionEvent) {
        MenuClienteController.getInstancia().cargarVista("/com/example/proyectopizzeria/ambos/editar_perfil.fxml");
    }
}
