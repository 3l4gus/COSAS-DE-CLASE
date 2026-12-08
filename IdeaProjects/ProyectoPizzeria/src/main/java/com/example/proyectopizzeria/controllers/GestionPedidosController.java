package com.example.proyectopizzeria.controllers;

import com.example.proyectopizzeria.dao.PedidoDAO;
import com.example.proyectopizzeria.entity.Pedido;
import com.example.proyectopizzeria.util.Alertas;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;

public class GestionPedidosController {

    @FXML
    private TableView<Pedido> tablaPedidos;

    @FXML
    private TableColumn<Pedido, String> colCliente, colImporte, colEstado;

    @FXML
    private TableColumn<Pedido, Void> colAcciones;

    @FXML
    public void initialize() {
        ArrayList<String> estados = new ArrayList<>(
                Arrays.asList("Pendiente", "En proceso", "A recoger")
        );

        colCliente.setCellValueFactory(new PropertyValueFactory<>("nombreCliente"));
        colImporte.setCellValueFactory(new PropertyValueFactory<>("importeTexto"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        colEstado.setCellFactory(col -> new TableCell<Pedido, String>() {

            final ComboBox<String> comboCelda = new ComboBox<>();

            {
                comboCelda.getItems().addAll(estados);
                comboCelda.getStyleClass().add("combo-estado");

                comboCelda.setOnAction(actionEvent -> {
                    Pedido pedido = getTableRow().getItem();

                    if (pedido == null) {
                        return;
                    }
                    pedido.setEstado(comboCelda.getValue());
                });
            }

            @Override
            protected void updateItem(String estado, boolean empty) {
                super.updateItem(estado, empty);

                if (empty) {
                    setGraphic(null);
                    return;
                }
                Pedido pedido = getTableRow().getItem();

                if (pedido == null) {
                    setGraphic(null);
                    return;
                }
                comboCelda.setValue(pedido.getEstado());
                setGraphic(comboCelda);
            }
        });

        colAcciones.setCellFactory(col -> new TableCell<Pedido, Void>() {

            ImageView imagen = new ImageView(
                    new Image(getClass().getResourceAsStream("/com/example/proyectopizzeria/images/guardar_granate.png"))
            );
            final Button btnGuardar = new Button();

            {
                imagen.setFitWidth(15);
                imagen.setFitHeight(15);

                btnGuardar.setGraphic(imagen);
                btnGuardar.getStyleClass().add("boton-transparente");

                btnGuardar.setOnAction(actionEvent -> {
                    Pedido pedido = getTableRow().getItem();

                    if (pedido == null) {
                        return;
                    }
                    guardarEstado(pedido);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);

                if (empty) {
                    setGraphic(null);
                    return;
                }
                setGraphic(btnGuardar);
            }
        });

        String error = cargarPedidos();

        if (error != null) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", error);
        }
    }

    public String cargarPedidos() {
        try {
            PedidoDAO pedidoDAO = new PedidoDAO();
            tablaPedidos.getItems().setAll(pedidoDAO.listarTodos());

            return null;
        } catch (SQLException e) {
            return "No se han podido cargar los pedidos: " + e.getMessage();
        }
    }

    public void guardarEstado(Pedido pedido) {
        try {
            PedidoDAO pedidoDAO = new PedidoDAO();
            pedidoDAO.actualizarEstado(pedido.getId(), pedido.getEstado());

            Alertas.mostrar(Alert.AlertType.INFORMATION, "Pedido",
                    "El estado de " + pedido.getNombreCliente() +
                            " se ha guardado correctamente.");

        } catch (SQLException e) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error",
                    "No se ha podido guardar el estado del pedido.");
        }
    }
}