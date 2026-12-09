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

    // Método que se ejecuta al hacer click en el botón de registrarse
    public void onRegistrarseButtonClick(ActionEvent actionEvent) throws IOException {

        // Guardamos los datos introducidos por el usuario
        String nombre = txtNombre.getText().trim();
        String usuario = txtUsuario.getText().trim();
        String email = txtEmail.getText().trim();
        String contrasena = txtContrasena.getText();
        String confirmar = txtConfirmarContrasena.getText();

        // Validamos el formato de los datos, si alguno no es válido se guardará un String en error
        String error = validarRegistro(nombre, usuario, email, contrasena, confirmar);

        // Si todo es válido guardamos el usuario en la base de datos
        if (error == null) {
            error = registrar(nombre, usuario, email, contrasena);
        }

        // Si ha habido algún error mostramos una ventana emergente y no seguimos
        if (error != null) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", error);
            return;
        }

        // Mostramos una ventana emergente confirmando el registro y volvemos al login
        Alertas.mostrar(Alert.AlertType.INFORMATION, "Registro", "Usuario registrado correctamente.");

        cambiarVista(actionEvent);
    }

    // Método que se ejecuta al hacer click en el botón de volver
    public void onVolverButtonClick(ActionEvent actionEvent) throws IOException {
        cambiarVista(actionEvent);
    }

    // Método que valida el nombre, el usuario, el correo y la contraseña, y que las dos
    // contraseñas coinciden. Devuelve el primer error que encuentre, o null si todo es válido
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

    // Método que guarda el usuario en la base de datos, comprobando antes que el usuario y el
    // correo no estén ya registrados. Devuelve un String error si no se ha podido registrar
    public String registrar(String nombre, String usuario, String email, String contrasena) {
        try {
            UsuarioDAO usuarioDAO = new UsuarioDAO();

            // Comprobamos que no existe otro usuario con el mismo nombre de usuario
            if (usuarioDAO.consultarPorUsuario(usuario) != null) {
                return "Ya existe un usuario con ese nombre.";
            }

            // Comprobamos que no existe otra cuenta con el mismo correo
            if (usuarioDAO.consultarPorEmail(email) != null) {
                return "Ya existe una cuenta con ese correo.";
            }

            // Creamos el usuario con los datos introducidos y lo guardamos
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

    // Método que cambia la vista actual por la del login
    public void cambiarVista(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/proyectopizzeria/ambos/login.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 500, 350);

        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();

        stage.setScene(scene);
        stage.show();
    }
}