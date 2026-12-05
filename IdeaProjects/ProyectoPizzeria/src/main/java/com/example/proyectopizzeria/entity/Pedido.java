package com.example.proyectopizzeria.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pedido {
    private int id;
    private int idUsuario;
    private int idPizza;
    private String fecha;
    private int cantidad;
    private double precio;
    private double importe;
    private String estado;
    private String nombreCliente;
    private String nombrePizza;

    public String getPrecioTexto() {
        return String.format("%.2f €", precio);
    }

    public String getImporteTexto() {
        return String.format("%.2f €", importe);
    }

    public String getPizzasTexto() {
        return nombrePizza + " x" + cantidad;
    }
}
