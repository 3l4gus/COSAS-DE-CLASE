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

    // Método que se ejecuta al cargar la vista
    @FXML
    public void initialize() {

        // Indicamos qué atributo de Pedido muestra cada columna
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fecha"));
        colPizza.setCellValueFactory(new PropertyValueFactory<>("nombrePizza"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precioTexto"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        // Cargamos la tabla al abrir la vista, si hay error mostrará una ventana emergente
        String error = cargarPedidos();

        if (error != null) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", error);
        }
    }

    // Método que carga en la tabla los pedidos del cliente que ha iniciado sesión y devuelve
    // un String error si no se han podido cargar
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