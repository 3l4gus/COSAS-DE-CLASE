package com.example.proyectopizzeria.controllers;

import com.example.proyectopizzeria.dao.PedidoDAO;
import com.example.proyectopizzeria.dao.PizzaDAO;
import com.example.proyectopizzeria.dao.UsuarioDAO;
import com.example.proyectopizzeria.util.Alertas;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;

import java.sql.SQLException;

public class InicioPropietarioController {

    @FXML
    Label lblPizzas, lblClientes, lblPedidos, lblDinero;

    // Método que se ejecuta al cargar la vista
    @FXML
    public void initialize() {

        // Cargamos el resumen, si hay error mostrará una ventana emergente
        String error = cargarResumen();

        if (error != null) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", error);
        }
    }

    // Método que consulta en la base de datos el número de pizzas, clientes y pedidos y el dinero
    // ingresado, y los muestra en las etiquetas. Devuelve un String error si no se ha podido cargar
    public String cargarResumen() {
        try {
            PizzaDAO pizzaDAO = new PizzaDAO();
            UsuarioDAO usuarioDAO = new UsuarioDAO();
            PedidoDAO pedidoDAO = new PedidoDAO();

            lblPizzas.setText(String.valueOf(pizzaDAO.contarActivas()));
            lblClientes.setText(String.valueOf(usuarioDAO.contarClientes()));
            lblPedidos.setText(String.valueOf(pedidoDAO.contarPedidos()));

            // Mostramos el dinero con 2 decimales
            lblDinero.setText(String.format("%.2f €", pedidoDAO.totalIngresos()));

            return null;
        } catch (SQLException e) {
            return "No se ha podido cargar el resumen.";
        }
    }
}