package com.example.proyectopizzeria.controllers;

import com.example.proyectopizzeria.dao.UsuarioDAO;
import com.example.proyectopizzeria.entity.Usuario;
import com.example.proyectopizzeria.util.Alertas;
import com.example.proyectopizzeria.util.SesionUsuario;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class LoginController {
    @FXML
    TextField txtUsuario, txtContrasena;

    public void onEntrarButtonClick(ActionEvent actionEvent) throws IOException {
        String usuario = txtUsuario.getText().trim();
        String contrasena = txtContrasena.getText();

        if (usuario.isEmpty() || contrasena.isEmpty()) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", "Introduce el usuario y la contraseña.");
            return;
        }

        Usuario u = null;

        try {
            u = login(usuario, contrasena);
        } catch (SQLException e) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error de base de datos",
                    "No se ha podido comprobar el usuario.");
            return;
        }

        if (u == null) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", "Datos incorrectos.");
            return;
        }
        SesionUsuario.setUsuarioActual(u);

        if (u.getTipo().equals("propietario")) {
            cambiarVista(actionEvent, "/com/example/proyectopizzeria/propietario/menu_propietario.fxml",
                    595, 390);
        }else{
            cambiarVista(actionEvent, "/com/example/proyectopizzeria/cliente/menu_cliente.fxml",
                    595, 390);
        }
    }

    public void onRegistrarseButtonClick(ActionEvent actionEvent) throws IOException {
        cambiarVista(actionEvent, "/com/example/proyectopizzeria/cliente/registro.fxml",
                500, 350);
    }

    public Usuario login(String usuario, String contrasena) throws SQLException {
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        return usuarioDAO.comprobarUsuario(usuario, contrasena);
    }

    // Método que cambia la vista actual por otra que le indicamos en los parámetros
    public void cambiarVista(ActionEvent actionEvent, String fxml, int ancho, int alto) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(fxml));
        Scene scene = new Scene(fxmlLoader.load(), ancho, alto);

        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();

        stage.setScene(scene);
        stage.show();
    }
}
