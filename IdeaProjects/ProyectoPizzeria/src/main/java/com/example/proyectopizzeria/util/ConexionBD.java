package com.example.proyectopizzeria.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    // Datos para conectarnos a la base de datos MySQL
    private final String USER = "root";
    private final String PWD = "root";
    private final String URL = "jdbc:mysql://localhost:3306/pizzeria_olivera";

    // Método que abre una conexión con la base de datos y la devuelve. Si no se puede conectar,
    // muestra un mensaje por consola y devuelve null
    public Connection abrirConexion() {
        Connection con = null;

        try {
            con = DriverManager.getConnection(URL, USER, PWD);
        } catch (SQLException e) {
            System.out.println("Error de conexión.");
            e.printStackTrace();
        }
        return con;
    }
}