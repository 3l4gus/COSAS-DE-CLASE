package com.example.proyectopizzeria.controllers;

import com.example.proyectopizzeria.dao.PizzaDAO;
import com.example.proyectopizzeria.entity.Pizza;
import com.example.proyectopizzeria.util.Alertas;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

import java.sql.SQLException;

public class GestionPizzasController {

    @FXML
    private TableView<Pizza> tablaPizzas;

    @FXML
    private TableColumn<Pizza, String> colNombre, colPrecio, colDisponibilidad;

    @FXML
    private TableColumn<Pizza, Void> colAcciones;

    // Método que se ejecuta al cargar la vista
    @FXML
    public void initialize() {

        // Indicamos qué atributo de Pizza muestra cada columna
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precioTexto"));
        colDisponibilidad.setCellValueFactory(new PropertyValueFactory<>("disponibilidad"));

        // Creamos la celda de la columna de acciones, que mostrará un botón para modificar
        // la pizza y otro para darla de baja
        colAcciones.setCellFactory(col -> new TableCell<Pizza, Void>() {

            // Imágenes de los dos botones
            ImageView imagenModificar = new ImageView(
                    new Image(getClass().getResourceAsStream(
                            "/com/example/proyectopizzeria/images/lapiz_granate.png"))
            );
            ImageView imagenBaja = new ImageView(
                    new Image(getClass().getResourceAsStream(
                            "/com/example/proyectopizzeria/images/basura_granate.png"))
            );

            final Button btnModificar = new Button();
            final Button btnBaja = new Button();

            // Caja que coloca los dos botones uno al lado del otro
            final HBox cajaBotones = new HBox(5, btnModificar, btnBaja);

            // Bloque que se ejecuta al crear la celda: configuramos las imágenes y los botones
            {
                imagenModificar.setFitWidth(15);
                imagenModificar.setFitHeight(15);

                imagenBaja.setFitWidth(15);
                imagenBaja.setFitHeight(15);

                btnModificar.setGraphic(imagenModificar);
                btnModificar.getStyleClass().add("boton-transparente");

                btnBaja.setGraphic(imagenBaja);
                btnBaja.getStyleClass().add("boton-transparente");

                btnModificar.setOnAction(actionEvent -> {

                    // Obtenemos la pizza de la fila en la que se ha pulsado el botón
                    Pizza pizza = getTableRow().getItem();

                    if (pizza == null) {
                        return;
                    }

                    // Le pasamos la pizza al formulario para que muestre sus datos y cargamos la vista
                    FormularioPizzaController.pizzaModificar = pizza;

                    MenuPropietarioController.getInstancia().cargarVista("/com/example/proyectopizzeria/propietario/formulario_pizza.fxml");
                });

                btnBaja.setOnAction(actionEvent -> {

                    // Obtenemos la pizza de la fila en la que se ha pulsado el botón
                    Pizza pizza = getTableRow().getItem();

                    if (pizza == null) {
                        return;
                    }
                    darDeBaja(pizza);
                });
            }

            // Método que se ejecuta cada vez que se pinta la celda: muestra los botones solo en las filas con datos
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);

                if (empty) {
                    setGraphic(null);
                    return;
                }
                setGraphic(cajaBotones);
            }
        });

        // Cargamos la tabla al abrir la vista, si hay error mostrará una ventana emergente
        String error = cargarPizzas();

        if (error != null) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", error);
        }
    }

    // Método que se ejecuta al hacer click en el botón de nueva pizza
    @FXML
    public void onNuevaPizzaButtonClick(ActionEvent actionEvent) {

        // Dejamos pizzaModificar a null para que el formulario aparezca vacío y cree una pizza nueva
        FormularioPizzaController.pizzaModificar = null;
        MenuPropietarioController.getInstancia().cargarVista("/com/example/proyectopizzeria/propietario/formulario_pizza.fxml");
    }

    // Método que carga en la tabla todas las pizzas y devuelve un String error
    // si no se han podido cargar
    public String cargarPizzas() {
        try {
            PizzaDAO pizzaDAO = new PizzaDAO();
            tablaPizzas.getItems().setAll(pizzaDAO.listarTodas());

            return null;
        } catch (SQLException e) {
            return "No se han podido cargar las pizzas.";
        }
    }

    // Método que da de baja una pizza tras pedir confirmación, y vuelve a cargar la tabla
    private void darDeBaja(Pizza pizza) {

        // Si la pizza ya estaba dada de baja avisamos y no hacemos nada
        if (!pizza.isActiva()) {
            Alertas.mostrar(Alert.AlertType.INFORMATION, "Pizza", "Esta pizza ya está dada de baja.");
            return;
        }

        // Pedimos confirmación, si el usuario cancela no se hace nada
        if (!Alertas.confirmar("Dar de baja", "¿Quieres dar de baja la pizza " + pizza.getNombre() + "?")) {
            return;
        }

        try {
            PizzaDAO pizzaDAO = new PizzaDAO();
            pizzaDAO.darDeBaja(pizza.getId());

            Alertas.mostrar(Alert.AlertType.INFORMATION, "Pizza",
                    "La pizza " + pizza.getNombre() + " se ha dado de baja correctamente."
            );

            // Recargamos la tabla para que se actualice con la baja
            String error = cargarPizzas();

            if (error != null) {
                Alertas.mostrar(Alert.AlertType.ERROR, "Error", error);
            }
        } catch (SQLException e) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", "No se ha podido dar de baja la pizza.");
        }
    }
}