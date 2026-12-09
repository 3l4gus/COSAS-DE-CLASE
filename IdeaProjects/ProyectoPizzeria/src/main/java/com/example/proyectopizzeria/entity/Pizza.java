package com.example.proyectopizzeria.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Pizza {
    private int id;
    private String nombre;
    private String descripcion;
    private double precio;
    private String imagen;
    private boolean activa;

    // Método que devuelve el precio con 2 decimales y el símbolo del euro, para mostrarlo en la tabla
    public String getPrecioTexto() {
        return String.format("%.2f €", precio);
    }
}
