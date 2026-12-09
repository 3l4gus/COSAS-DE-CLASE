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

    // Método que se ejecuta al cargar la vista
    @FXML
    public void initialize() {

        // Cargamos las pizzas al abrir la vista, si hay error mostrará una ventana emergente
        String error = cargarPizzas();

        if (error != null) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", error);
        }
    }

    // Método que añade al contenedor una tarjeta por cada pizza activa y devuelve un
    // String error si no se han podido cargar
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

    // Método que crea la tarjeta de una pizza con su imagen, nombre, precio y botón de comprar
    public VBox crearTarjetaPizza(Pizza pizza) {

        // Imagen de la pizza, que se busca en la carpeta de imágenes con el nombre guardado en la base de datos
        ImageView imagen = new ImageView(
                new Image(getClass().getResourceAsStream("/com/example/proyectopizzeria/images/" + pizza.getImagen()))
        );
        imagen.setFitWidth(90);
        imagen.setFitHeight(90);
        imagen.setPreserveRatio(true);

        Label lblNombre = new Label(pizza.getNombre());
        lblNombre.getStyleClass().add("label-negrita");

        Label lblPrecio = new Label(pizza.getPrecioTexto());

        // Botón que, al pulsarlo, lanza la compra de esta pizza
        Button btnComprar = new Button("Comprar");
        btnComprar.getStyleClass().add("boton-granate");
        btnComprar.setOnAction(actionEvent -> comprar(pizza));

        // Colocamos todos los elementos uno debajo de otro dentro de la tarjeta
        VBox tarjeta = new VBox(5, imagen, lblNombre, lblPrecio, btnComprar);
        tarjeta.setAlignment(Pos.CENTER);
        tarjeta.setPadding(new Insets(20));
        tarjeta.setPrefWidth(120);
        tarjeta.getStyleClass().add("vbox-redondos");

        return tarjeta;
    }

    // Método que realiza la compra de una pizza tras pedir confirmación
    public void comprar(Pizza pizza) {

        // Pedimos confirmación, si el usuario cancela no se hace nada
        if (!Alertas.confirmar("Confirmar pedido", "¿Quieres confirmar la compra de esta pizza?")) {
            return;
        }

        // Guardamos el pedido en la base de datos, si hay error mostrará una ventana emergente
        String error = guardarPedido(pizza);

        if (error != null) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", error);
            return;
        }

        Alertas.mostrar(Alert.AlertType.INFORMATION, "Pedido realizado",
                "Tu pedido de " + pizza.getNombre() + " se ha registrado correctamente.");
    }

    // Método que guarda en la base de datos un pedido de una pizza para el cliente que ha
    // iniciado sesión. Devuelve un String error si no se ha podido guardar
    private String guardarPedido(Pizza pizza) {

        // Creamos el pedido con el cliente, la pizza, la cantidad y el precio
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