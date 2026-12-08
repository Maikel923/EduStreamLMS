
package com.edustream.proyectofinal.vistas;

import javax.swing.*;
import java.awt.*;

public class EstudiantesProfesor extends JFrame {

    public EstudiantesProfesor() {

        setTitle("Consultar estudiantes");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        JLabel titulo = new JLabel("Lista de estudiantes");
        titulo.setBounds(120, 30, 250, 30);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(titulo);

        JLabel estudiante1 = new JLabel("1. David Gonzalez");
        estudiante1.setBounds(80, 100, 250, 25);
        panel.add(estudiante1);

        JLabel estudiante2 = new JLabel("2. Estudiante de ejemplo");
        estudiante2.setBounds(80, 140, 250, 25);
        panel.add(estudiante2);

        JLabel estudiante3 = new JLabel("3. Estudiante de prueba");
        estudiante3.setBounds(80, 180, 250, 25);
        panel.add(estudiante3);

        JButton btnRegresar = new JButton("Regresar");
        btnRegresar.setBounds(150, 240, 130, 35);
        panel.add(btnRegresar);

        btnRegresar.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                MenuProfesor ventana = new MenuProfesor();
                ventana.setVisible(true);
                dispose();
            }
        });

        add(panel);
    }
}
