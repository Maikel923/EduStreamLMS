package com.mycompany.edustreamlms.seguridad;

import com.edustream.edustream.Usuario;

public class Sesion {

    private static Usuario Usuario_que_logueamos;


    public void iniciarSesion(Usuario usuario) {

        Usuario_que_logueamos = usuario;

        System.out.println("Sesion iniciada correctamente.");
    }


    public Usuario getUsuario_que_logueamos() {

        return Usuario_que_logueamos;
    }


    public boolean sesionActiva() {

        return Usuario_que_logueamos != null;
    }


    public void cerrarSesion() {

        Usuario_que_logueamos = null;

        System.out.println("Sesion cerrada correctamente.");
    }
}
