package com.example.proyectopizzeria.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TopCliente {
    private int posicion;
    private String nombre;
    private int totalPizzas;
}
