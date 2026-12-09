package com.example.proyectopizzeria.util;

// Todos los métodos devuelven un String con el mensaje de error si el dato no es válido,
// o null si es válido
public class Validaciones {

    // Método para validar que el nombre y apellidos no estén vacíos
    public static String validarNombre(String nombre) {
        if (nombre == null || nombre.isEmpty()) {
            return "El nombre y apellidos no pueden estar vacíos.";
        }
        return null;
    }

    // Método para validar que el nombre de usuario no esté vacío
    public static String validarUsuario(String usuario) {
        if (usuario == null || usuario.isEmpty()) {
            return "El nombre de usuario no puede estar vacío.";
        }
        return null;
    }

    // Método para validar que el correo electrónico no esté vacío
    public static String validarEmail(String email) {
        if (email == null || email.isEmpty()) {
            return "El correo electrónico no puede estar vacío.";
        }
        return null;
    }

    // Método para validar que la contraseña no esté vacía
    public static String validarContrasena(String contrasena) {
        if (contrasena == null || contrasena.isEmpty()) {
            return "La contraseña no puede estar vacía.";
        }
        return null;
    }

    // Método para validar que el precio no esté vacío, sea un número y sea mayor que 0
    public static String validarPrecio(String precioTexto) {
        if (precioTexto == null || precioTexto.trim().isEmpty()) {
            return "El precio no puede estar vacío.";
        }

        try {
            // Cambiamos la coma por un punto antes de convertir el texto a número, si no se puede
            // convertirlo salta la excepción
            double precio = Double.parseDouble(precioTexto.trim().replace(',', '.'));

            if (precio <= 0) {
                return "El precio debe ser mayor que 0.";
            }
        } catch (NumberFormatException e) {
            return "Introduce un precio válido.";
        }
        return null;
    }
}