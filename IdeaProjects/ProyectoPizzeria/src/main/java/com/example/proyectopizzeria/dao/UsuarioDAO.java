package com.example.proyectopizzeria.dao;

import com.example.proyectopizzeria.entity.Usuario;
import com.example.proyectopizzeria.util.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {
    private ConexionBD conexionBD = new ConexionBD();

    public Usuario consultarPorUsuario(String usuario) throws SQLException {
        return consultarUnDato("usuario", usuario);
    }

    public Usuario consultarPorEmail(String email) throws SQLException {
        return consultarUnDato("email", email);
    }

    public Usuario consultarUnDato(String columna, String dato) throws SQLException {
        String sql = "SELECT * FROM usuarios WHERE " + columna + " = ?";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, dato);

        ResultSet rs = ps.executeQuery();

        Usuario u = null;

        if (rs.next()) {
            u = crearUsuario(rs);
        }
        ps.close();
        con.close();

        return u;
    }

    public void registrarUsuario(Usuario u) throws SQLException {
        String sql = "INSERT INTO usuarios (nombre, usuario, email, password, tipo, activo) "
                + "VALUES (?, ?, ?, ?, 'cliente', TRUE)";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, u.getNombre());
        ps.setString(2, u.getUsuario());
        ps.setString(3, u.getEmail());
        ps.setString(4, u.getPassword());

        ps.executeUpdate();

        ps.close();
        con.close();
    }

    public Usuario crearUsuario(ResultSet rs) throws SQLException {
        Usuario u = new Usuario();

        u.setId(rs.getInt("id"));
        u.setNombre(rs.getString("nombre"));
        u.setUsuario(rs.getString("usuario"));
        u.setEmail(rs.getString("email"));
        u.setPassword(rs.getString("password"));
        u.setTipo(rs.getString("tipo"));
        u.setActivo(rs.getBoolean("activo"));

        return u;
    }

    public Usuario comprobarUsuario(String usuario, String contrasena) throws SQLException {
        String sql = "SELECT * FROM usuarios WHERE usuario = ? AND BINARY password = ? AND activo = TRUE";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, usuario);
        ps.setString(2, contrasena);

        ResultSet rs = ps.executeQuery();

        Usuario u = null;

        if (rs.next()) {
            u = crearUsuario(rs);
        }
        ps.close();
        con.close();

        return u;
    }

    public void modificarUsuario(Usuario u) throws SQLException {
        String sql = "UPDATE usuarios SET nombre = ?, usuario = ?, email = ?, password = ? WHERE id = ?";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, u.getNombre());
        ps.setString(2, u.getUsuario());
        ps.setString(3, u.getEmail());
        ps.setString(4, u.getPassword());
        ps.setInt(5, u.getId());

        ps.executeUpdate();

        ps.close();
        con.close();
    }
}