package com.example.proyectopizzeria.util;

public class Validaciones {
    public static String validarNombre(String nombre) {
        if (nombre == null || nombre.isEmpty()) {
            return "El nombre y apellidos no pueden estar vacíos.";
        }
        return null;
    }

    public static String validarUsuario(String usuario) {
        if (usuario == null || usuario.isEmpty()) {
            return "El nombre de usuario no puede estar vacío.";
        }
        return null;
    }

    public static String validarEmail(String email) {
        if (email == null || email.isEmpty()) {
            return "El correo electrónico no puede estar vacío.";
        }
        return null;
    }

    public static String validarContrasena(String contrasena) {
        if (contrasena == null || contrasena.isEmpty()) {
            return "La contraseña no puede estar vacía.";
        }
        return null;
    }
}
