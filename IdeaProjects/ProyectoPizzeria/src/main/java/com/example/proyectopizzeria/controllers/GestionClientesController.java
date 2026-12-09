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

    // Método que se ejecuta al cargar la vista
    @FXML
    public void initialize() {

        // Indicamos qué atributo de Usuario muestra cada columna
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colUsuario.setCellValueFactory(new PropertyValueFactory<>("usuario"));
        colCorreo.setCellValueFactory(new PropertyValueFactory<>("email"));

        // Creamos la celda de la columna de acciones, que mostrará un botón para dar de baja al cliente
        colAcciones.setCellFactory(col -> new TableCell<Usuario, Void>() {

            // Imagen de la papelera que se mostrará dentro del botón
            ImageView imagen = new ImageView(
                    new Image(getClass().getResourceAsStream(
                            "/com/example/proyectopizzeria/images/basura_granate.png"))
            );
            final Button btnBaja = new Button();

            // Bloque que se ejecuta al crear la celda: configuramos la imagen y el botón
            {
                imagen.setFitWidth(15);
                imagen.setFitHeight(15);

                btnBaja.setGraphic(imagen);
                btnBaja.getStyleClass().add("boton-transparente");

                btnBaja.setOnAction(actionEvent -> {

                    // Obtenemos el cliente de la fila en la que se ha pulsado el botón
                    Usuario cliente = getTableRow().getItem();

                    // Si la fila está vacía no hacemos nada
                    if (cliente == null) {
                        return;
                    }

                    darDeBaja(cliente);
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

                setGraphic(btnBaja);
            }
        });

        // Cada vez que se escribe en el buscador se vuelve a cargar la tabla filtrada
        txtBuscar.textProperty().addListener(
                (obs, anterior, nuevo) -> cargarClientes()
        );

        // Cargamos la tabla al abrir la vista, si hay error mostrará una ventana emergente
        String error = cargarClientes();

        if (error != null) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", error);
        }
    }

    // Método que carga en la tabla los clientes que coinciden con el texto del textField
    // y devuelve un String error si no se han podido cargar
    public String cargarClientes() {
        try {
            UsuarioDAO usuarioDAO = new UsuarioDAO();
            tablaClientes.getItems().setAll(usuarioDAO.listarClientes(txtBuscar.getText().trim()));

            return null;
        } catch (SQLException e) {
            return "No se han podido cargar los clientes.";
        }
    }

    // Método que da de baja a un cliente tras pedir confirmación, y vuelve a cargar la tabla
    public void darDeBaja(Usuario cliente) {

        // Pedimos confirmación, si el usuario cancela no se hace nada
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

            // Recargamos la tabla para que se actualice con la baja
            String error = cargarClientes();

            if (error != null) {
                Alertas.mostrar(Alert.AlertType.ERROR, "Error", error);
            }
        } catch (SQLException e) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", "No se ha podido dar de baja al cliente.");
        }
    }
}
