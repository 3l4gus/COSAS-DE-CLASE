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
    private String importeTexto;
    private String precioTexto;

    // Método que devuelve el importe con 2 decimales y el símbolo del euro
    public String getImporteTexto() {
        return String.format("%.2f €", importe);
    }

    // Método que devuelve el precio con 2 decimales y el símbolo del euro
    public String getPrecioTexto() {
        return String.format("%.2f €", precio);
    }
}
