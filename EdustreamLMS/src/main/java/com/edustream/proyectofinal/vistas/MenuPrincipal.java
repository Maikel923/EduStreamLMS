package com.edustream.proyectofinal.vistas;

import com.edustream.edustream.Estudiante;
import com.edustream.edustream.Usuario;
import javax.swing.*;
import java.awt.*;
import com.mycompany.edustreamlms.seguridad.Sesion;
import com.mycompany.edustreamlms.seguridad.Seguridad;

public class MenuPrincipal extends JFrame {

    private final Usuario usuario;
    private final Sesion sesion = new Sesion();
    private final Seguridad seguridad = new Seguridad();

    public MenuPrincipal(Usuario usuario) { 
        this.usuario = usuario;
  
        setTitle("EduStream - Menú principal");
        setSize(420, 330);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 35, 20, 35));

        JLabel titulo = new JLabel(
                "Bienvenido, " + usuario.getNombre(),
                SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));

        JLabel rol = new JLabel(
                "Tipo de usuario: " + usuario.getRol(),
                SwingConstants.CENTER);

        JButton btnCursos = new JButton(
                usuario instanceof Estudiante
                        ? "Consultar cursos"
                        : "Gestionar cursos");

        JButton btnInscripciones = new JButton(
                usuario instanceof Estudiante
                        ? "Realizar matrícula"
                        : "Ver estudiantes matriculados");

        JButton btnCerrar = new JButton("Cerrar sesión");

        btnCursos.addActionListener(e -> {
            if (seguridad.verificarSesion(sesion)) {
                new VentanaCursos(usuario).setVisible(true);
                dispose();
            }
        });

        btnInscripciones.addActionListener(e -> {

            if (usuario instanceof Estudiante) {

                if (seguridad.permitirMatricula(sesion, usuario.getId())) {
                    new VentanaInscripciones((Estudiante) usuario).setVisible(true);
                    dispose();
                }

            } else {

                if (seguridad.verificarSesion(sesion)) {
                    new VentanaEstudiantesCurso(usuario).setVisible(true);
                    dispose();
                }

            }
        });

        btnCerrar.addActionListener(e -> {
            sesion.cerrarSesion();
            new VentanaLogin().setVisible(true);
            dispose();
        });

        panel.add(titulo);
        panel.add(rol);
        panel.add(btnCursos);
        panel.add(btnInscripciones);
        panel.add(btnCerrar);

        add(panel);
    }
}
