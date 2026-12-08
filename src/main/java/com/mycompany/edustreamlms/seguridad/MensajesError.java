package com.mycompany.edustreamlms.seguridad;

import javax.swing.JOptionPane;

public class MensajesError {

    // Mensaje que se mostrara cuando no existe una sesion activa
    public static void sesionNoActiva() {

        JOptionPane.showMessageDialog(null,
                "Debes de iniciar sesion para continuar.",
                "Sesion no activa",
                JOptionPane.WARNING_MESSAGE);
    }

    // Mensaje cuando el usuario no tiene permisos neceserarios
    public static void accesoDenegado() {

        JOptionPane.showMessageDialog(null,
                "No tienes suficientes permisos para realizar esta operacion.",
                "Access denied",
                JOptionPane.ERROR_MESSAGE);
    }

    // Mensaje ante falla de la conexion con Mysql
    public static void errorConexion() {

        JOptionPane.showMessageDialog(null,
                "No es posible establecer la conexion con la base de datos.",
                "Error de conexion",
                JOptionPane.ERROR_MESSAGE);
    }

    // Mensaje cuando ocurre un error en la solicitud
    public static void errorConsulta() {

        JOptionPane.showMessageDialog(null,
                "No se pudo realizar la solicitud solicitada.",
                "Error de consulta",
                JOptionPane.ERROR_MESSAGE);
    }

    // Mensaje cuando ocurre un error durante la matricula
    public static void errorMatricula() {

        JOptionPane.showMessageDialog(null,
                "No es posible completar el proceso de matricula.",
                "Error de matricula",
                JOptionPane.ERROR_MESSAGE);
    }

    // Mensaje cuando el estudiante ya se encuentra matriculado
    public static void matriculaDuplicada() {

        JOptionPane.showMessageDialog(null,
                "El estudiante ya se encuentra matriculado actualmente en este curso.",
                "Matricula duplicada",
                JOptionPane.WARNING_MESSAGE);
    }
}
