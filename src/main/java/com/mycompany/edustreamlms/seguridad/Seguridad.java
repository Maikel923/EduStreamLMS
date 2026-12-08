package com.mycompany.edustreamlms.seguridad;

import com.edustream.edustream.Profesor;
import com.edustream.edustream.Estudiante;
import com.edustream.edustream.Usuario;

public class Seguridad {

    public boolean verificarSesion(Sesion sesion) {

        if (sesion == null || !sesion.sesionActiva()) {

            MensajesError.sesionNoActiva();

            return false;
        }

        return true;
    }

    public boolean permitirProfesor(Sesion sesion) {

        if (!verificarSesion(sesion)) {

            return false;
        }

        if (sesion.getUsuario_que_logueamos() instanceof Profesor) {

            return true;
        }

        MensajesError.accesoDenegado();

        return false;
    }

    public boolean permitirEstudiante(Sesion sesion) {

        if (!verificarSesion(sesion)) {

            return false;
        }

        if (sesion.getUsuario_que_logueamos() instanceof Estudiante) {

            return true;
        }

        MensajesError.accesoDenegado();

        return false;
    }


    public boolean verificarUsuario(Sesion sesion, Usuario usuario) {

        if (!verificarSesion(sesion)) {

            return false;
        }

        if (usuario != null
                && sesion.getUsuario_que_logueamos() == usuario
                && (usuario instanceof Profesor
                || usuario instanceof Estudiante)) {

            return true;
        }

        MensajesError.accesoDenegado();

        return false;
    }


    public boolean permitirCursoProfesor(Sesion sesion, int idProfesor) {

        if (!permitirProfesor(sesion)) {

            return false;
        }

        if (sesion.getUsuario_que_logueamos().getId() == idProfesor) {

            return true;
        }

        MensajesError.accesoDenegado();

        return false;
    }

 
    public boolean permitirMatricula(Sesion sesion, int idEstudiante) {

        if (!permitirEstudiante(sesion)) {

            return false;
        }

        if (sesion.getUsuario_que_logueamos().getId() == idEstudiante) {

            return true;
        }

        MensajesError.accesoDenegado();

        return false;
    }
}
