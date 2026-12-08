package com.example.proyectopizzeria.controllers;

import com.example.proyectopizzeria.dao.UsuarioDAO;
import com.example.proyectopizzeria.entity.Usuario;
import com.example.proyectopizzeria.util.Alertas;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.sql.SQLException;

public class GestionClientesController {

    @FXML
    TextField txtBuscar;

    @FXML
    TableView<Usuario> tablaClientes;

    @FXML
    TableColumn<Usuario, String> colNombre, colUsuario, colCorreo;

    @FXML
    TableColumn<Usuario, Void> colAcciones;

    @FXML
    public void initialize() {
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colUsuario.setCellValueFactory(new PropertyValueFactory<>("usuario"));
        colCorreo.setCellValueFactory(new PropertyValueFactory<>("email"));

        colAcciones.setCellFactory(col -> new TableCell<Usuario, Void>() {

            ImageView imagen = new ImageView(
                    new Image(getClass().getResourceAsStream(
                            "/com/example/proyectopizzeria/images/basura_granate.png"))
            );
            final Button btnBaja = new Button();

            {
                imagen.setFitWidth(15);
                imagen.setFitHeight(15);

                btnBaja.setGraphic(imagen);
                btnBaja.getStyleClass().add("boton-transparente");

                btnBaja.setOnAction(actionEvent -> {
                    Usuario cliente = getTableRow().getItem();

                    if (cliente == null) {
                        return;
                    }

                    darDeBaja(cliente);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);

                if (empty) {
                    setGraphic(null);
                    return;
                }

                setGraphic(btnBaja);
            }
        });

        txtBuscar.textProperty().addListener(
                (obs, anterior, nuevo) -> cargarClientes()
        );

        String error = cargarClientes();

        if (error != null) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", error);
        }
    }

    public String cargarClientes() {
        try {
            UsuarioDAO usuarioDAO = new UsuarioDAO();
            tablaClientes.getItems().setAll(usuarioDAO.listarClientes(txtBuscar.getText().trim()));

            return null;
        } catch (SQLException e) {
            return "No se han podido cargar los clientes.";
        }
    }

    public void darDeBaja(Usuario cliente) {
        if (!Alertas.confirmar(
                "Dar de baja",
                "¿Quieres dar de baja a " + cliente.getNombre() + "? No podrá volver a iniciar sesión."
        )) {
            return;
        }

        try {
            UsuarioDAO usuarioDAO = new UsuarioDAO();
            usuarioDAO.darDeBaja(cliente.getId());

            Alertas.mostrar(
                    Alert.AlertType.INFORMATION, "Cliente",
                    "El cliente " + cliente.getNombre() + " se ha dado de baja correctamente."
            );

            String error = cargarClientes();

            if (error != null) {
                Alertas.mostrar(Alert.AlertType.ERROR, "Error", error);
            }
        } catch (SQLException e) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", "No se ha podido dar de baja al cliente.");
        }
    }
}
