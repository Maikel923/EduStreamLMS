
package com.edustream.proyectofinal.vistas;

import javax.swing.*;
import java.awt.*;

public class MenuProfesor extends JFrame {

    private String idProfesor;

    // Constructor
    public MenuProfesor() {
        this("P001");
    }

    // Constructor que recibe el ID del profesor
    public MenuProfesor(String idProfesor) {

        this.idProfesor = idProfesor;

        setTitle("Panel del Profesor");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        JLabel titulo = new JLabel("Panel del Profesor");
        titulo.setBounds(130, 30, 250, 30);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(titulo);

        JLabel lblProfesor = new JLabel("ID del profesor: " + idProfesor);
        lblProfesor.setBounds(130, 65, 220, 25);
        panel.add(lblProfesor);

        JButton btnEstudiantes = new JButton("Consultar estudiantes");
        btnEstudiantes.setBounds(110, 110, 220, 40);
        panel.add(btnEstudiantes);

        JButton btnCursos = new JButton("Gestionar cursos");
        btnCursos.setBounds(110, 170, 220, 40);
        panel.add(btnCursos);

        JButton btnCerrar = new JButton("Cerrar sesión");
        btnCerrar.setBounds(110, 240, 220, 40);
        panel.add(btnCerrar);

        // Consultar estudiantes
        btnEstudiantes.addActionListener(new java.awt.event.ActionListener() {

            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {

                EstudiantesProfesor ventana = new EstudiantesProfesor();
                ventana.setVisible(true);

                dispose();
            }
        });

        // Gestionar cursos
        btnCursos.addActionListener(new java.awt.event.ActionListener() {

            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {

                GestionCursosProfesor ventana =
                        new GestionCursosProfesor(idProfesor);

                ventana.setVisible(true);

                dispose();
            }
        });

        // Cerrar sesión
        btnCerrar.addActionListener(new java.awt.event.ActionListener() {

            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {

                Login ventana = new Login();
                ventana.setVisible(true);

                dispose();
            }
        });

        add(panel);
    }
}
