package com.example.proyectopizzeria.util;

import com.example.proyectopizzeria.entity.Usuario;
import lombok.Getter;
import lombok.Setter;

public class SesionUsuario {

    @Setter
    @Getter
    private static Usuario usuarioActual;

    public static void cerrarSesion() {
        usuarioActual = null;
    }
}
