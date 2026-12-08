
package com.edustream.proyectofinal.vistas;

import javax.swing.*;
import java.awt.*;

public class MenuEstudiante extends JFrame {

    // Atributos
    private JLabel lblTitulo;
    private JLabel lblBienvenida;

    private JButton btnInformacion;
    private JButton btnCursos;
    private JButton btnMatricula;
    private JButton btnCerrarSesion;

    // Constructor
    public MenuEstudiante(String usuario) {

        setTitle("Menu del Estudiante");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel principal
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        // Titulo
        lblTitulo = new JLabel("Menu del Estudiante");
        lblTitulo.setBounds(130, 30, 300, 35);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));

        // Bienvenida
        lblBienvenida = new JLabel("Bienvenido, " + usuario);
        lblBienvenida.setBounds(160, 80, 250, 25);

        // Boton informacion
        btnInformacion = new JButton("Mi informacion");
        btnInformacion.setBounds(140, 130, 220, 35);

        btnInformacion.addActionListener(new java.awt.event.ActionListener() {

            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {

                InformacionEstudiante ventana = new InformacionEstudiante();
                ventana.setVisible(true);

                dispose();
            }
        });

        // Boton consultar cursos
        btnCursos = new JButton("Consultar cursos existentes");
        btnCursos.setBounds(110, 175, 280, 35);

        btnCursos.addActionListener(new java.awt.event.ActionListener() {

            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {

                CursosEstudiante ventana = new CursosEstudiante(usuario);
                ventana.setVisible(true);

                dispose();
            }
        });

        // Boton matricula
        btnMatricula = new JButton("Realizar matricula");
        btnMatricula.setBounds(140, 220, 220, 35);

        btnMatricula.addActionListener(new java.awt.event.ActionListener() {

            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {

                MatriculaEstudiante ventana = new MatriculaEstudiante(usuario);
                ventana.setVisible(true);

                dispose();
            }
        });

        // Boton cerrar sesion
        btnCerrarSesion = new JButton("Cerrar sesion");
        btnCerrarSesion.setBounds(140, 280, 220, 35);

        btnCerrarSesion.addActionListener(new java.awt.event.ActionListener() {

            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {

                Login ventana = new Login();
                ventana.setVisible(true);

                dispose();
            }
        });

        // Agregar componentes
        panel.add(lblTitulo);
        panel.add(lblBienvenida);
        panel.add(btnInformacion);
        panel.add(btnCursos);
        panel.add(btnMatricula);
        panel.add(btnCerrarSesion);

        add(panel);
    }
}
