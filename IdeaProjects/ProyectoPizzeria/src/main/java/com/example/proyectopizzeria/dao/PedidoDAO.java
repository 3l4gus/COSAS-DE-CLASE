package com.example.proyectopizzeria.dao;

import com.example.proyectopizzeria.entity.Pedido;
import com.example.proyectopizzeria.util.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PedidoDAO {
    private ConexionBD conexionBD = new ConexionBD();

    public void insertar(Pedido p) throws SQLException {
        String sql = "INSERT INTO pedidos (id_usuario, id_pizza, fecha, cantidad, precio, importe, estado) "
                + "VALUES (?, ?, NOW(), ?, ?, ?, 'Pendiente')";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, p.getIdUsuario());
        ps.setInt(2, p.getIdPizza());
        ps.setInt(3, p.getCantidad());
        ps.setDouble(4, p.getPrecio());
        ps.setDouble(5, p.getImporte());

        ps.executeUpdate();

        ps.close();
        con.close();
    }

    public ArrayList<Pedido> listarPorUsuario(int idUsuario) throws SQLException {

        String sql = "SELECT p.*, pz.nombre "
                + "FROM pedidos p JOIN pizzas pz ON pz.id = p.id_pizza "
                + "WHERE p.id_usuario = ? ORDER BY p.fecha DESC";

        ArrayList<Pedido> pedidos = new ArrayList<>();

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, idUsuario);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Pedido p = new Pedido();

            p.setId(rs.getInt("id"));
            p.setIdUsuario(rs.getInt("id_usuario"));
            p.setIdPizza(rs.getInt("id_pizza"));
            p.setFecha(rs.getString("fecha"));
            p.setCantidad(rs.getInt("cantidad"));
            p.setPrecio(rs.getDouble("precio"));
            p.setImporte(rs.getDouble("importe"));
            p.setEstado(rs.getString("estado"));
            p.setNombrePizza(rs.getString("nombre"));

            pedidos.add(p);
        }
        ps.close();
        con.close();

        return pedidos;
    }
}
