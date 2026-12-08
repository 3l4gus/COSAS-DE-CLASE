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
    private TableColumn<Pizza, String> colNombre, colPrecio, colStock;

    @FXML
    private TableColumn<Pizza, Void> colAcciones;

    @FXML
    public void initialize() {
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precioTexto"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("disponibilidad"));

        colAcciones.setCellFactory(col -> new TableCell<Pizza, Void>() {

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
            final HBox cajaBotones = new HBox(5, btnModificar, btnBaja);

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
                    Pizza pizza = getTableRow().getItem();

                    if (pizza == null) {
                        return;
                    }
                    FormularioPizzaController.pizzaModificar = pizza;

                    MenuPropietarioController.getInstancia().cargarVista("/com/example/proyectopizzeria/propietario/formulario_pizza.fxml");
                });

                btnBaja.setOnAction(actionEvent -> {
                    Pizza pizza = getTableRow().getItem();

                    if (pizza == null) {
                        return;
                    }
                    darDeBaja(pizza);
                });
            }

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

        String error = cargarPizzas();

        if (error != null) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", error);
        }
    }

    @FXML
    public void onNuevaPizzaButtonClick(ActionEvent actionEvent) {
        FormularioPizzaController.pizzaModificar = null;
        MenuPropietarioController.getInstancia().cargarVista("/com/example/proyectopizzeria/propietario/formulario_pizza.fxml");
    }

    public String cargarPizzas() {
        try {
            PizzaDAO pizzaDAO = new PizzaDAO();
            tablaPizzas.getItems().setAll(pizzaDAO.listarTodas());

            return null;
        } catch (SQLException e) {
            return "No se han podido cargar las pizzas.";
        }
    }

    private void darDeBaja(Pizza pizza) {
        if (!pizza.isActiva()) {
            Alertas.mostrar(Alert.AlertType.INFORMATION, "Pizza", "Esta pizza ya está dada de baja.");
            return;
        }

        if (!Alertas.confirmar("Dar de baja", "¿Quieres dar de baja la pizza " + pizza.getNombre() + "?")) {
            return;
        }

        try {
            PizzaDAO pizzaDAO = new PizzaDAO();
            pizzaDAO.darDeBaja(pizza.getId());

            Alertas.mostrar(Alert.AlertType.INFORMATION, "Pizza",
                    "La pizza " + pizza.getNombre() + " se ha dado de baja correctamente."
            );

            String error = cargarPizzas();

            if (error != null) {
                Alertas.mostrar(Alert.AlertType.ERROR, "Error", error);
            }
        } catch (SQLException e) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", "No se ha podido dar de baja la pizza.");
        }
    }
}
