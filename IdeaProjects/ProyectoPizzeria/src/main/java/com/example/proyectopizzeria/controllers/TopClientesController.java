package com.example.proyectopizzeria.controllers;

import com.example.proyectopizzeria.dao.PedidoDAO;
import com.example.proyectopizzeria.entity.TopCliente;
import com.example.proyectopizzeria.util.Alertas;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;

public class TopClientesController {

    @FXML
    TableView<TopCliente> tablaTop;

    @FXML
    TableColumn<TopCliente, Integer> colTop, colTotal;

    @FXML
    TableColumn<TopCliente, String> colCliente;

    // Método que se ejecuta al cargar la vista
    @FXML
    public void initialize() {

        // Indicamos qué atributo de TopCliente muestra cada columna
        colTop.setCellValueFactory(new PropertyValueFactory<>("posicion"));
        colCliente.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("totalPizzas"));

        // Cargamos la tabla al abrir la vista, si hay error mostrará una ventana emergente
        String error = cargarTop();

        if (error != null) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", error);
        }
    }

    // Método que carga en la tabla los 5 clientes que más pizzas han comprado y devuelve
    // un String error si no se han podido cargar
    public String cargarTop() {
        try {
            PedidoDAO pedidoDAO = new PedidoDAO();
            tablaTop.getItems().setAll(pedidoDAO.top5Clientes());

            return null;
        } catch (SQLException e) {
            return "No se ha podido cargar el ranking.";
        }
    }
}