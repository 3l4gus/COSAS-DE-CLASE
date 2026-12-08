package com.example.proyectopizzeria.controllers;

import com.example.proyectopizzeria.dao.PizzaDAO;
import com.example.proyectopizzeria.entity.Pizza;
import com.example.proyectopizzeria.util.Alertas;
import com.example.proyectopizzeria.util.Validaciones;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;

import java.io.File;
import java.sql.SQLException;

public class FormularioPizzaController {
    public static Pizza pizzaModificar;

    @FXML
    TextField txtNombre, txtDescripcion, txtPrecio, txtImagen;

    public void initialize(){
        if (pizzaModificar != null) {
            txtNombre.setText(pizzaModificar.getNombre());
            txtDescripcion.setText(pizzaModificar.getDescripcion());
            txtPrecio.setText(String.valueOf(pizzaModificar.getPrecio()));
            txtImagen.setText(pizzaModificar.getImagen());
        }
    }

    public void onGuardarButtonClick(ActionEvent actionEvent) {
        String nombre = txtNombre.getText().trim();
        String descripcion = txtDescripcion.getText().trim();
        String precioTexto = txtPrecio.getText().trim();
        String imagen = txtImagen.getText().trim();

        if (nombre.isEmpty()) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", "El nombre de la pizza no puede estar vacío.");
            return;
        }

        if (imagen.isEmpty()) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", "Debes seleccionar una imagen.");
            return;
        }

        String errorPrecio = Validaciones.validarPrecio(precioTexto);

        if (errorPrecio != null) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", errorPrecio);
            return;
        }
        double precio = Double.parseDouble(precioTexto.trim().replace(',', '.'));

        Pizza pizza;

        if (pizzaModificar == null) {
            pizza = new Pizza();
        } else {
            pizza = pizzaModificar;
        }
        pizza.setNombre(nombre);
        pizza.setDescripcion(descripcion);
        pizza.setPrecio(precio);
        pizza.setImagen(imagen);
        pizza.setActiva(true);

        try {
            PizzaDAO pizzaDAO = new PizzaDAO();

            if (pizzaModificar == null) {
                pizza.setActiva(true);
                pizzaDAO.insertar(pizza);

                Alertas.mostrar(Alert.AlertType.INFORMATION, "Pizza", "La pizza se ha guardado correctamente.");
            } else {
                pizzaDAO.modificar(pizza);

                Alertas.mostrar(Alert.AlertType.INFORMATION, "Pizza", "La pizza se ha modificado correctamente.");
            }
            pizzaModificar = null;

            MenuPropietarioController.getInstancia().cargarVista("/com/example/proyectopizzeria/propietario/gestion_pizzas.fxml");
        } catch (SQLException e) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", "No se ha podido guardar la pizza.");
        }
    }

    public void onCancelarButtonClick(ActionEvent actionEvent) {
        pizzaModificar = null;
        MenuPropietarioController.getInstancia().cargarVista("/com/example/proyectopizzeria/propietario/gestion_pizzas.fxml");
    }

    public void elegirImagen() {
        FileChooser selector = new FileChooser();

        selector.setTitle("Seleccionar imagen de la pizza");

        selector.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Imágenes", "*.png", "*.jpg", "*.jpeg")
        );
        File archivo = selector.showOpenDialog(txtImagen.getScene().getWindow());

        if (archivo != null) {
            txtImagen.setText(archivo.toURI().toString());
        }
    }
}
