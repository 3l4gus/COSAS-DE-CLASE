package com.example.proyectopizzeria.controllers;

import com.example.proyectopizzeria.dao.UsuarioDAO;
import com.example.proyectopizzeria.entity.Usuario;
import com.example.proyectopizzeria.util.Alertas;
import com.example.proyectopizzeria.util.Validaciones;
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

public class RegistroController {
    @FXML
    TextField txtNombre, txtUsuario, txtEmail, txtContrasena, txtConfirmarContrasena;

    public void onRegistrarseButtonClick(ActionEvent actionEvent) throws IOException {
        String nombre = txtNombre.getText().trim();
        String usuario = txtUsuario.getText().trim();
        String email = txtEmail.getText().trim();
        String contrasena = txtContrasena.getText();
        String confirmar = txtConfirmarContrasena.getText();

        String error = validarRegistro(nombre, usuario, email, contrasena, confirmar);

        if (error == null) {
            error = registrar(nombre, usuario, email, contrasena);
        }

        if (error != null) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", error);
            return;
        }
        Alertas.mostrar(Alert.AlertType.INFORMATION, "Registro", "Usuario registrado correctamente.");

        cambiarVista(actionEvent);
    }

    public void onVolverButtonClick(ActionEvent actionEvent) throws IOException {
        cambiarVista(actionEvent);
    }

    public String validarRegistro(String nombre, String usuario, String email, String contrasena, String confirmar) {
        String error = Validaciones.validarNombre(nombre);

        if (error == null) {
            error = Validaciones.validarUsuario(usuario);
        }

        if (error == null) {
            error = Validaciones.validarEmail(email);
        }

        if (error == null) {
            error = Validaciones.validarContrasena(contrasena);
        }

        if (error == null && !contrasena.equals(confirmar)) {
            error = "Las contraseñas no coinciden.";
        }
        return error;
    }

    public String registrar(String nombre, String usuario, String email, String contrasena) {
        try {
            UsuarioDAO usuarioDAO = new UsuarioDAO();

            if (usuarioDAO.consultarPorUsuario(usuario) != null) {
                return "Ya existe un usuario con ese nombre.";
            }

            if (usuarioDAO.consultarPorEmail(email) != null) {
                return "Ya existe una cuenta con ese correo.";
            }
            Usuario u = new Usuario();

            u.setNombre(nombre);
            u.setUsuario(usuario);
            u.setEmail(email);
            u.setPassword(contrasena);

            usuarioDAO.registrarUsuario(u);

            return null;
        } catch (SQLException e) {
            return "No se ha podido registrar el usuario.";
        }
    }

    // Método que cambia la vista actual por otra que le indicamos en los parámetros
    public void cambiarVista(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/proyectopizzeria/ambos/login.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 500, 350);

        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();

        stage.setScene(scene);
        stage.show();
    }
}
