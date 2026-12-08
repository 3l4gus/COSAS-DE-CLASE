package com.example.proyectopizzeria.dao;

import com.example.proyectopizzeria.entity.Pedido;
import com.example.proyectopizzeria.entity.TopCliente;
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

    public void actualizarEstado(int idPedido, String estado) throws SQLException {
        String sql = "UPDATE pedidos SET estado = ? WHERE id = ?";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, estado);
        ps.setInt(2, idPedido);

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
            Pedido p = crearPedido(rs);
            p.setNombrePizza(rs.getString("nombre"));
            pedidos.add(p);
        }
        ps.close();
        con.close();

        return pedidos;
    }

    public int contarPedidos() throws SQLException {
        String sql = "SELECT COUNT(*) FROM pedidos";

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

    public double totalIngresos() throws SQLException {
        String sql = "SELECT SUM(importe) FROM pedidos";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        double total = 0;

        if (rs.next()) {
            total = rs.getDouble(1);
        }
        ps.close();
        con.close();

        return total;
    }

    public ArrayList<TopCliente> top5Clientes() throws SQLException {
        String sql = "SELECT u.nombre, SUM(p.cantidad) AS total "
                + "FROM pedidos p JOIN usuarios u ON u.id = p.id_usuario "
                + "GROUP BY u.id, u.nombre ORDER BY total DESC LIMIT 5";

        ArrayList<TopCliente> top = new ArrayList<>();

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        int posicion = 1;

        while (rs.next()) {
            top.add(new TopCliente(posicion, rs.getString("nombre"), rs.getInt("total")));
            posicion++;
        }
        ps.close();
        con.close();

        return top;
    }

    public ArrayList<Pedido> listarTodos() throws SQLException {
        String sql = "SELECT p.*, u.nombre AS nombre_cliente "
                + "FROM pedidos p "
                + "JOIN usuarios u ON u.id = p.id_usuario "
                + "ORDER BY p.fecha DESC";

        ArrayList<Pedido> pedidos = new ArrayList<>();

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Pedido p = crearPedido(rs);
            p.setNombreCliente(rs.getString("nombre_cliente"));
            pedidos.add(p);
        }
        ps.close();
        con.close();

        return pedidos;
    }

    public Pedido crearPedido(ResultSet rs) throws SQLException {
        Pedido p = new Pedido();

        p.setId(rs.getInt("id"));
        p.setIdUsuario(rs.getInt("id_usuario"));
        p.setIdPizza(rs.getInt("id_pizza"));
        p.setFecha(rs.getString("fecha"));
        p.setCantidad(rs.getInt("cantidad"));
        p.setPrecio(rs.getDouble("precio"));
        p.setImporte(rs.getDouble("importe"));
        p.setEstado(rs.getString("estado"));

        return p;
    }
}
