package com.example.proyectopizzeria.dao;

import com.example.proyectopizzeria.entity.Usuario;
import com.example.proyectopizzeria.util.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class UsuarioDAO {

    // Objeto utilizado para abrir conexiones con la base de datos
    private ConexionBD conexionBD = new ConexionBD();

    // Método que devuelve el usuario con ese nombre de usuario, o null si no existe
    public Usuario consultarPorUsuario(String usuario) throws SQLException {
        return consultarUnDato("usuario", usuario);
    }

    // Método que devuelve el usuario con ese correo, o null si no existe
    public Usuario consultarPorEmail(String email) throws SQLException {
        return consultarUnDato("email", email);
    }

    // Método que busca un usuario por la columna que le indicamos
    public Usuario consultarUnDato(String columna, String dato) throws SQLException {
        String sql = "SELECT * FROM usuarios WHERE " + columna + " = ?";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, dato);

        ResultSet rs = ps.executeQuery();

        // Si hay resultado creamos el usuario, si no se devolverá null
        Usuario u = null;

        if (rs.next()) {
            u = crearUsuario(rs);
        }
        ps.close();
        con.close();

        return u;
    }

    // Método que guarda un nuevo usuario en la base de datos. Siempre se registra como cliente y activo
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

    // Método que crea un Usuario a partir de la fila actual de un ResultSet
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

    // Método que devuelve el usuario si el usuario y la contraseña son correctos y está dado de alta,
    // o null si no. BINARY hace que la contraseña distinga entre mayúsculas y minúsculas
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

    // Método que actualiza el nombre, usuario, correo y contraseña de un usuario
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

    // Método que devuelve el número de clientes que están dados de alta
    public int contarClientes() throws SQLException {
        String sql = "SELECT COUNT(*) FROM usuarios WHERE tipo = 'cliente' AND activo = TRUE";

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

    // Método que devuelve los clientes dados de alta cuyo nombre, usuario o correo contienen el
    // texto del filtro, ordenados por nombre
    public ArrayList<Usuario> listarClientes(String filtro) throws SQLException {
        String sql = "SELECT * FROM usuarios WHERE tipo = 'cliente' AND activo = TRUE "
                + "AND (nombre LIKE ? OR usuario LIKE ? OR email LIKE ?) ORDER BY nombre";

        ArrayList<Usuario> clientes = new ArrayList<>();

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        String patronSql = "%" + filtro + "%";
        ps.setString(1, patronSql);
        ps.setString(2, patronSql);
        ps.setString(3, patronSql);

        ResultSet rs = ps.executeQuery();

        // Añadimos a la lista cada cliente encontrado
        while (rs.next()) {
            clientes.add(crearUsuario(rs));
        }
        ps.close();
        con.close();

        return clientes;
    }

    // Método que da de baja a un cliente (no se borra de la base de datos, solo se marca como
    // no activo). Se comprueba el tipo para que no se pueda dar de baja a un propietario
    public void darDeBaja(int id) throws SQLException {
        String sql = "UPDATE usuarios SET activo = FALSE WHERE id = ? AND tipo = 'cliente'";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        ps.executeUpdate();

        ps.close();
        con.close();
    }
}