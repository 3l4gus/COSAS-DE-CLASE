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

    public int contarActivas() throws SQLException {
        String sql = "SELECT COUNT(*) FROM pizzas WHERE activa = TRUE";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        int total = 0;

        if (rs.next()) {
            total = rs.getInt(1);
        }
        ps.close();
        con.close();

        return total;
    }

    public void insertar(Pizza p) throws SQLException {
        String sql = "INSERT INTO pizzas (nombre, descripcion, precio, imagen, activa) VALUES (?, ?, ?, ?, ?)";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, p.getNombre());
        ps.setString(2, p.getDescripcion());
        ps.setDouble(3, p.getPrecio());
        ps.setString(4, p.getImagen());
        ps.setBoolean(5, p.isActiva());

        ps.executeUpdate();

        ps.close();
        con.close();
    }

    public void modificar(Pizza p) throws SQLException {
        String sql = "UPDATE pizzas SET nombre = ?, descripcion = ?, precio = ?, imagen = ?, activa = ? WHERE id = ?";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, p.getNombre());
        ps.setString(2, p.getDescripcion());
        ps.setDouble(3, p.getPrecio());
        ps.setString(4, p.getImagen());
        ps.setBoolean(5, p.isActiva());
        ps.setInt(6, p.getId());

        ps.executeUpdate();

        ps.close();
        con.close();
    }

    public void darDeBaja(int id) throws SQLException {
        String sql = "UPDATE pizzas SET activa = FALSE WHERE id = ?";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        ps.executeUpdate();

        ps.close();
        con.close();
    }
}
