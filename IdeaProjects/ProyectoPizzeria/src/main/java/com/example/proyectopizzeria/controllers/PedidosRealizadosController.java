package com.example.proyectopizzeria.controllers;

import com.example.proyectopizzeria.dao.PedidoDAO;
import com.example.proyectopizzeria.entity.Pedido;
import com.example.proyectopizzeria.util.Alertas;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;

public class PedidosRealizadosController {

    @FXML
    TableView<Pedido> tablaPedidos;

    @FXML
    TableColumn<Pedido, String> colFecha, colPizza, colPrecio, colEstado;

    @FXML
    public void initialize() {
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fecha"));
        colPizza.setCellValueFactory(new PropertyValueFactory<>("nombrePizza"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precioTexto"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        String error = cargarPedidos();

        if (error != null) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", error);
        }
    }

    private String cargarPedidos() {
        try {
            PedidoDAO pedidoDAO = new PedidoDAO();
            tablaPedidos.getItems().setAll(pedidoDAO.listarPorUsuario(LoginController.getUsuarioActual().getId()));

            return null;
        } catch (SQLException e) {
            return "No se han podido cargar tus pedidos.";
        }
    }
}
