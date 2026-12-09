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

    // Pizza que se va a modificar. Si es null, el formulario crea una pizza nueva.
    // Es static para poder pasarla desde la vista de gestión de pizzas
    public static Pizza pizzaModificar;

    @FXML
    TextField txtNombre, txtDescripcion, txtPrecio, txtImagen;

    // Método que se ejecuta al cargar la vista
    public void initialize(){

        // Si estamos modificando una pizza, mostramos sus datos actuales en el formulario
        if (pizzaModificar != null) {
            txtNombre.setText(pizzaModificar.getNombre());
            txtDescripcion.setText(pizzaModificar.getDescripcion());
            txtPrecio.setText(String.valueOf(pizzaModificar.getPrecio()));
            txtImagen.setText(pizzaModificar.getImagen());
        }
    }

    // Método que se ejecuta al hacer click en el botón de guardar
    public void onGuardarButtonClick(ActionEvent actionEvent) {

        // Guardamos los datos introducidos por el usuario
        String nombre = txtNombre.getText().trim();
        String descripcion = txtDescripcion.getText().trim();
        String precioTexto = txtPrecio.getText().trim();
        String imagen = txtImagen.getText().trim();

        // Comprobamos que el nombre y la imagen no están vacíos
        if (nombre.isEmpty()) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", "El nombre de la pizza no puede estar vacío.");
            return;
        }

        if (imagen.isEmpty()) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", "Debes seleccionar una imagen.");
            return;
        }

        // Validamos el formato del precio, si no es válido mostrará una ventana emergente de error
        String errorPrecio = Validaciones.validarPrecio(precioTexto);

        if (errorPrecio != null) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", errorPrecio);
            return;
        }

        // Convertimos el precio a número, cambiando la coma por un punto
        double precio = Double.parseDouble(precioTexto.trim().replace(',', '.'));

        // Si no hay pizza que modificar creamos una nueva, si la hay trabajamos con ella
        Pizza pizza;

        if (pizzaModificar == null) {
            pizza = new Pizza();
        } else {
            pizza = pizzaModificar;
        }

        // Guardamos en la pizza los datos del formulario
        pizza.setNombre(nombre);
        pizza.setDescripcion(descripcion);
        pizza.setPrecio(precio);
        pizza.setImagen(imagen);
        pizza.setActiva(true);

        try {
            PizzaDAO pizzaDAO = new PizzaDAO();

            // Si es nueva la insertamos en la base de datos, si no la modificamos
            if (pizzaModificar == null) {
                pizza.setActiva(true);
                pizzaDAO.insertar(pizza);

                Alertas.mostrar(Alert.AlertType.INFORMATION, "Pizza", "La pizza se ha guardado correctamente.");
            } else {
                pizzaDAO.modificar(pizza);

                Alertas.mostrar(Alert.AlertType.INFORMATION, "Pizza", "La pizza se ha modificado correctamente.");
            }

            // Volvemos a la gestión de pizzas
            pizzaModificar = null;

            MenuPropietarioController.getInstancia().cargarVista("/com/example/proyectopizzeria/propietario/gestion_pizzas.fxml");
        } catch (SQLException e) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", "No se ha podido guardar la pizza.");
        }
    }

    // Método que se ejecuta al hacer click en el botón de cancelar
    public void onCancelarButtonClick(ActionEvent actionEvent) {

        // Descartamos la pizza que se estaba modificando y volvemos a la gestión de pizzas
        pizzaModificar = null;
        MenuPropietarioController.getInstancia().cargarVista("/com/example/proyectopizzeria/propietario/gestion_pizzas.fxml");
    }

    // Método que abre un selector de archivos para elegir la imagen de la pizza
    public void elegirImagen() {
        FileChooser selector = new FileChooser();

        selector.setTitle("Seleccionar imagen de la pizza");

        // Solo permitimos elegir archivos de imagen
        selector.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Imágenes", "*.png", "*.jpg", "*.jpeg")
        );
        File archivo = selector.showOpenDialog(txtImagen.getScene().getWindow());

        // Si se ha elegido un archivo, mostramos su ruta en el campo de texto
        if (archivo != null) {
            txtImagen.setText(archivo.toURI().toString());
        }
    }
}