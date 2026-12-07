package com.example.proyectopizzeria.dao;

import com.example.proyectopizzeria.entity.Pizza;
import com.example.proyectopizzeria.util.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PizzaDAO {
    private ConexionBD conexionBD = new ConexionBD();

    public ArrayList<Pizza> listar(String sql) throws SQLException {
        ArrayList<Pizza> pizzas = new ArrayList<>();

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Pizza p = new Pizza();

            p.setId(rs.getInt("id"));
            p.setNombre(rs.getString("nombre"));
            p.setDescripcion(rs.getString("descripcion"));
            p.setPrecio(rs.getDouble("precio"));
            p.setImagen(rs.getString("imagen"));
            p.setActiva(rs.getBoolean("activa"));

            pizzas.add(p);
        }
        ps.close();
        con.close();

        return pizzas;
    }

    public ArrayList<Pizza> listarTodas() throws SQLException {
        return listar("SELECT * FROM pizzas ORDER BY nombre");
    }

    public ArrayList<Pizza> listarActivas() throws SQLException {
        return listar("SELECT * FROM pizzas WHERE activa = TRUE ORDER BY nombre");
    }
}
