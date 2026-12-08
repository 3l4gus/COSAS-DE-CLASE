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

    // Método que se ejecuta al cargar la vista
    @FXML
    public void initialize() {

        // Mostramos los datos actuales del usuario que ha iniciado sesión
        Usuario u = LoginController.getUsuarioActual();

        txtNombre.setText(u.getNombre());
        txtUsuario.setText(u.getUsuario());
        txtEmail.setText(u.getEmail());
        txtContrasena.setText(u.getPassword());
    }

    // Método que se ejecuta al hacer click en el botón de guardar
    public void onGuardarButtonClick(ActionEvent actionEvent) {

        // Guardamos los datos introducidos por el usuario
        String nombre = txtNombre.getText().trim();
        String usuario = txtUsuario.getText().trim();
        String email = txtEmail.getText().trim();
        String contrasena = txtContrasena.getText();

        // Validamos el formato de los datos, si alguno no es válido se guardará el error en un String
        String error = validarCambios(nombre, usuario, email, contrasena);

        // Si todo es válido guardamos los cambios en la base de datos
        if (error == null) {
            error = guardarCambios(nombre, usuario, email, contrasena);
        }

        // Si ha habido algún error mostramos una ventana emergente y no seguimos
        if (error != null) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", error);
            return;
        }
        Alertas.mostrar(Alert.AlertType.INFORMATION, "Perfil", "Los datos se han actualizado correctamente.");

        // Volvemos a la pantalla de inicio del menú que corresponde al tipo de usuario
        if (LoginController.getUsuarioActual().getTipo().equals("propietario")) {
            MenuPropietarioController.getInstancia().cargarVista("/com/example/proyectopizzeria/propietario/inicio_propietario.fxml");
        } else {
            MenuClienteController.getInstancia().cargarVista("/com/example/proyectopizzeria/cliente/inicio_cliente.fxml");
        }
    }

    // Método que valida el nombre, el usuario, el correo y la contraseña. Devuelve el primer
    // error que encuentre, o null si todo es válido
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

    // Método que actualiza el usuario en la base de datos, comprobando antes que el nuevo usuario y
    // el nuevo correo no pertenezcan a otra persona. Devuelve un String error si no se ha podido guardar
    public String guardarCambios(String nombre, String usuario, String email, String contrasena) {
        Usuario actual = LoginController.getUsuarioActual();

        try {
            UsuarioDAO usuarioDAO = new UsuarioDAO();

            // Si existe otro usuario distinto del actual con ese nombre de usuario, no se puede usar
            Usuario otro = usuarioDAO.consultarPorUsuario(usuario);

            if (otro != null && otro.getId() != actual.getId()) {
                return "Ya existe un usuario con ese nombre.";
            }

            // Lo mismo con el correo
            otro = usuarioDAO.consultarPorEmail(email);

            if (otro != null && otro.getId() != actual.getId()) {
                return "Ya existe una cuenta con ese correo.";
            }

            // Creamos el usuario con los datos nuevos, manteniendo su id, tipo y estado
            Usuario actualizado = new Usuario(actual.getId(), nombre, usuario, email, contrasena,
                    actual.getTipo(), actual.isActivo());

            usuarioDAO.modificarUsuario(actualizado);

            // Actualizamos el usuario guardado en la sesión para que tenga los datos nuevos
            LoginController.setUsuarioActual(actualizado);

            return null;
        } catch (SQLException e) {
            return "No se han podido guardar los cambios.";
        }
    }
}