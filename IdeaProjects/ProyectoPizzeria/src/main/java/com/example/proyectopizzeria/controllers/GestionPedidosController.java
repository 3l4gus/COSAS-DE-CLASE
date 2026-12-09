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

    // Método que se ejecuta al cargar la vista
    @FXML
    public void initialize() {

        // Estados que puede tener un pedido, se mostrarán en el ComboBox de cada fila
        ArrayList<String> estados = new ArrayList<>(
                Arrays.asList("Pendiente", "En proceso", "A recoger")
        );

        // Indicamos qué atributo de Pedido muestra cada columna
        colCliente.setCellValueFactory(new PropertyValueFactory<>("nombreCliente"));
        colImporte.setCellValueFactory(new PropertyValueFactory<>("importeTexto"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        // Creamos la celda de la columna estado, que mostrará un ComboBox para cambiar el estado
        // del pedido directamente desde la tabla
        colEstado.setCellFactory(col -> new TableCell<Pedido, String>() {

            // ComboBox que se mostrará dentro de la celda
            final ComboBox<String> comboCelda = new ComboBox<>();

            // Bloque que se ejecuta al crear la celda: añadimos los estados al ComboBox
            {
                comboCelda.getItems().addAll(estados);
                comboCelda.getStyleClass().add("combo-estado");

                comboCelda.setOnAction(actionEvent -> {

                    // Obtenemos el pedido de la fila en la que se ha cambiado el estado
                    Pedido pedido = getTableRow().getItem();

                    if (pedido == null) {
                        return;
                    }

                    // Guardamos el nuevo estado en el pedido (en la base de datos se guarda al pulsar el botón)
                    pedido.setEstado(comboCelda.getValue());
                });
            }

            // Método que se ejecuta cada vez que se pinta la celda: muestra el ComboBox con
            // el estado actual del pedido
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

        // Creamos la celda de la columna de acciones, que mostrará un botón para guardar el estado
        colAcciones.setCellFactory(col -> new TableCell<Pedido, Void>() {

            // Imagen del botón de guardar
            ImageView imagen = new ImageView(
                    new Image(getClass().getResourceAsStream("/com/example/proyectopizzeria/images/guardar_granate.png"))
            );
            final Button btnGuardar = new Button();

            // Bloque que se ejecuta al crear la celda: configuramos la imagen y el botón
            {
                imagen.setFitWidth(15);
                imagen.setFitHeight(15);

                btnGuardar.setGraphic(imagen);
                btnGuardar.getStyleClass().add("boton-transparente");

                btnGuardar.setOnAction(actionEvent -> {

                    // Obtenemos el pedido de la fila en la que se ha pulsado el botón
                    Pedido pedido = getTableRow().getItem();

                    if (pedido == null) {
                        return;
                    }
                    guardarEstado(pedido);
                });
            }

            // Método que se ejecuta cada vez que se pinta la celda: muestra el botón solo en las filas con datos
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

        // Cargamos la tabla al abrir la vista, si hay error mostrará una ventana emergente
        String error = cargarPedidos();

        if (error != null) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", error);
        }
    }

    // Método que carga en la tabla todos los pedidos y devuelve un String error
    // si no se han podido cargar
    public String cargarPedidos() {
        try {
            PedidoDAO pedidoDAO = new PedidoDAO();
            tablaPedidos.getItems().setAll(pedidoDAO.listarTodos());

            return null;
        } catch (SQLException e) {
            return "No se han podido cargar los pedidos: " + e.getMessage();
        }
    }

    // Método que guarda en la base de datos el estado que tiene el pedido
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