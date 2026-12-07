package com.example.proyectopizzeria.controllers;

import com.example.proyectopizzeria.dao.UsuarioDAO;
import com.example.proyectopizzeria.entity.Usuario;
import com.example.proyectopizzeria.util.Alertas;
import com.example.proyectopizzeria.util.Validaciones;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

import java.sql.SQLException;

public class EditarPerfilController {

    @FXML
    TextField txtNombre, txtUsuario, txtEmail, txtContrasena;

    @FXML
    public void initialize() {
        Usuario u = LoginController.getUsuarioActual();

        txtNombre.setText(u.getNombre());
        txtUsuario.setText(u.getUsuario());
        txtEmail.setText(u.getEmail());
        txtContrasena.setText(u.getPassword());
    }

    public void onGuardarButtonClick(ActionEvent actionEvent) {
        String nombre = txtNombre.getText().trim();
        String usuario = txtUsuario.getText().trim();
        String email = txtEmail.getText().trim();
        String contrasena = txtContrasena.getText();

        String error = validarCambios(nombre, usuario, email, contrasena);

        if (error == null) {
            error = guardarCambios(nombre, usuario, email, contrasena);
        }

        if (error != null) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", error);
            return;
        }
        Alertas.mostrar(Alert.AlertType.INFORMATION, "Perfil", "Los datos se han actualizado correctamente.");

        if (LoginController.getUsuarioActual().getTipo().equals("propietario")) {
            MenuPropietarioController.getInstancia().cargarVista("/com/example/proyectopizzeria/propietario/inicio_propietario.fxml");
        } else {
            MenuClienteController.getInstancia().cargarVista("/com/example/proyectopizzeria/cliente/inicio_cliente.fxml");
        }
    }

    public String validarCambios(String nombre, String usuario, String email, String contrasena) {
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
        return error;
    }

    public String guardarCambios(String nombre, String usuario, String email, String contrasena) {
        Usuario actual = LoginController.getUsuarioActual();

        try {
            UsuarioDAO usuarioDAO = new UsuarioDAO();

            Usuario otro = usuarioDAO.consultarPorUsuario(usuario);

            if (otro != null && otro.getId() != actual.getId()) {
                return "Ya existe un usuario con ese nombre.";
            }
            otro = usuarioDAO.consultarPorEmail(email);

            if (otro != null && otro.getId() != actual.getId()) {
                return "Ya existe una cuenta con ese correo.";
            }
            Usuario actualizado = new Usuario(actual.getId(), nombre, usuario, email, contrasena,
                    actual.getTipo(), actual.isActivo());

            usuarioDAO.modificarUsuario(actualizado);
            LoginController.setUsuarioActual(actualizado);

            return null;
        } catch (SQLException e) {
            return "No se han podido guardar los cambios.";
        }
    }
}
