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

    @FXML
    public void initialize() {
        String error = cargarResumen();

        if (error != null) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", error);
        }
    }

    public String cargarResumen() {
        try {
            PizzaDAO pizzaDAO = new PizzaDAO();
            UsuarioDAO usuarioDAO = new UsuarioDAO();
            PedidoDAO pedidoDAO = new PedidoDAO();

            lblPizzas.setText(String.valueOf(pizzaDAO.contarActivas()));
            lblClientes.setText(String.valueOf(usuarioDAO.contarClientes()));
            lblPedidos.setText(String.valueOf(pedidoDAO.contarPedidos()));
            lblDinero.setText(String.format("%.2f €", pedidoDAO.totalIngresos()));

            return null;
        } catch (SQLException e) {
            return "No se ha podido cargar el resumen.";
        }
    }
}
