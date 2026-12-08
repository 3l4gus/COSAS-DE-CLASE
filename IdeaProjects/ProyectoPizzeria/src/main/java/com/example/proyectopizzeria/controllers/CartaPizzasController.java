package com.example.proyectopizzeria.controllers;

import com.example.proyectopizzeria.dao.PedidoDAO;
import com.example.proyectopizzeria.dao.PizzaDAO;
import com.example.proyectopizzeria.entity.Pedido;
import com.example.proyectopizzeria.entity.Pizza;
import com.example.proyectopizzeria.util.Alertas;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;

import java.sql.SQLException;

public class CartaPizzasController {
    @FXML
    private FlowPane contenedorPizzas;

    @FXML
    public void initialize() {
        String error = cargarPizzas();

        if (error != null) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", error);
        }
    }

    private String cargarPizzas() {
        try {
            PizzaDAO pizzaDAO = new PizzaDAO();

            for (Pizza pizza : pizzaDAO.listarActivas()) {
                contenedorPizzas.getChildren().add(crearTarjetaPizza(pizza));
            }
            return null;
        } catch (SQLException e) {
            return "No se ha podido cargar la carta.";
        }
    }

    public VBox crearTarjetaPizza(Pizza pizza) {
        ImageView imagen = new ImageView(
                new Image(getClass().getResourceAsStream("/com/example/proyectopizzeria/images/" + pizza.getImagen()))
        );
        imagen.setFitWidth(90);
        imagen.setFitHeight(90);
        imagen.setPreserveRatio(true);

        Label lblNombre = new Label(pizza.getNombre());
        lblNombre.getStyleClass().add("label-negrita");

        Label lblPrecio = new Label(pizza.getPrecioTexto());

        Button btnComprar = new Button("Comprar");
        btnComprar.getStyleClass().add("boton-granate");
        btnComprar.setOnAction(actionEvent -> comprar(pizza));

        VBox tarjeta = new VBox(5, imagen, lblNombre, lblPrecio, btnComprar);
        tarjeta.setAlignment(Pos.CENTER);
        tarjeta.setPadding(new Insets(20));
        tarjeta.setPrefWidth(120);
        tarjeta.getStyleClass().add("vbox-redondos");

        return tarjeta;
    }

    public void comprar(Pizza pizza) {
        if (!Alertas.confirmar("Confirmar pedido", "¿Quieres confirmar la compra de esta pizza?")) {
            return;
        }
        String error = guardarPedido(pizza);

        if (error != null) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", error);
            return;
        }

        Alertas.mostrar(Alert.AlertType.INFORMATION, "Pedido realizado",
                "Tu pedido de " + pizza.getNombre() + " se ha registrado correctamente.");
    }

    private String guardarPedido(Pizza pizza) {
        Pedido pedido = new Pedido();

        pedido.setIdUsuario(LoginController.getUsuarioActual().getId());
        pedido.setIdPizza(pizza.getId());
        pedido.setCantidad(1);
        pedido.setPrecio(pizza.getPrecio());
        pedido.setImporte(pizza.getPrecio());

        try {
            PedidoDAO pedidoDAO = new PedidoDAO();
            pedidoDAO.insertar(pedido);

            return null;
        } catch (SQLException e) {
            return "No se ha podido realizar el pedido.";
        }
    }
}