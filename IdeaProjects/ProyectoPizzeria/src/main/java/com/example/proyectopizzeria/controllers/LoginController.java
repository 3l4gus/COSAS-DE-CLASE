package com.example.proyectopizzeria.controllers;

import com.example.proyectopizzeria.dao.UsuarioDAO;
import com.example.proyectopizzeria.entity.Usuario;
import com.example.proyectopizzeria.util.Alertas;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import lombok.Getter;
import lombok.Setter;

import java.io.IOException;
import java.sql.SQLException;

public class LoginController {

    // Usuario que ha iniciado sesión, es static para poder usarlo desde las demás ventanas
    @Getter
    @Setter
    private static Usuario usuarioActual;

    // Método que borra el usuario que había iniciado sesión
    public static void cerrarSesion() {
        usuarioActual = null;
    }

    @FXML
    TextField txtUsuario, txtContrasena;

    // Usuario que devuelve la base de datos al comprobar el login
    private Usuario usuarioLogin;

    // Método que se ejecuta al hacer click en el botón de entrar
    public void onEntrarButtonClick(ActionEvent actionEvent) throws IOException, SQLException {

        // Guardamos el usuario y la contraseña introducidos
        String usuario = txtUsuario.getText().trim();
        String contrasena = txtContrasena.getText();

        // Comprobamos que no hay ningún campo vacío
        if (usuario.isEmpty() || contrasena.isEmpty()) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", "Introduce el usuario y la contraseña.");
            return;
        }

        // Comprobamos los datos en la base de datos, si no son correctos mostrará
        // una ventana emergente de error
        String error = login(usuario, contrasena);

        if (error != null) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", error);
            return;
        }

        // Guardamos el usuario para usarlo en las demás ventanas
        setUsuarioActual(usuarioLogin);

        // Según el tipo de usuario abrimos el menú del propietario o el del cliente
        if (usuarioLogin.getTipo().equals("propietario")) {
            cambiarVista(actionEvent, "/com/example/proyectopizzeria/propietario/menu_propietario.fxml",
                    595, 390);
        }else{
            cambiarVista(actionEvent, "/com/example/proyectopizzeria/cliente/menu_cliente.fxml",
                    595, 390);
        }
    }

    // Método que se ejecuta al hacer click en el botón de registrarse
    public void onRegistrarseButtonClick(ActionEvent actionEvent) throws IOException {
        cambiarVista(actionEvent, "/com/example/proyectopizzeria/cliente/registro.fxml",
                500, 350);
    }

    // Método que comprueba en la base de datos si el usuario y la contraseña son correctos.
    // Devuelve un String error si no lo son o si no se ha podido comprobar
    public String login(String usuario, String contrasena) {
        try {
            UsuarioDAO usuarioDAO = new UsuarioDAO();
            usuarioLogin = usuarioDAO.comprobarUsuario(usuario, contrasena);

            if (usuarioLogin == null) {
                return "Usuario o contraseña incorrectos.";
            }
            return null;
        } catch (SQLException e) {
            return "No se ha podido comprobar el usuario.";
        }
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