
package com.edustream.proyectofinal.vistas;

import javax.swing.*;
import java.awt.*;

public class InformacionEstudiante extends JFrame {

    // Atributos
    private JLabel lblTitulo;
    private JLabel lblNombre;
    private JLabel lblIdentificacion;
    private JLabel lblCorreo;
    private JLabel lblCarrera;

    private JButton btnRegresar;

    // Constructor
    public InformacionEstudiante() {

        setTitle("Informacion del Estudiante");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel principal
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        // Titulo
        lblTitulo = new JLabel("Informacion del Estudiante");
        lblTitulo.setBounds(100, 25, 350, 30);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 21));

        // Datos del estudiante
        lblNombre = new JLabel("Nombre: Estudiante de ejemplo");
        lblNombre.setBounds(60, 90, 350, 25);

        lblIdentificacion = new JLabel("Identificacion: 123456789");
        lblIdentificacion.setBounds(60, 130, 350, 25);

        lblCorreo = new JLabel("Correo: estudiante@gmail.com");
        lblCorreo.setBounds(60, 170, 350, 25);

        lblCarrera = new JLabel("Carrera: Ingenieria en Sistemas");
        lblCarrera.setBounds(60, 210, 350, 25);

        // Boton regresar
        btnRegresar = new JButton("Regresar");
        btnRegresar.setBounds(170, 260, 140, 30);

        btnRegresar.addActionListener(e -> {

            MenuEstudiante ventana = new MenuEstudiante("Estudiante");
            ventana.setVisible(true);

            this.dispose();

        });

        // Agregar componentes
        panel.add(lblTitulo);
        panel.add(lblNombre);
        panel.add(lblIdentificacion);
        panel.add(lblCorreo);
        panel.add(lblCarrera);
        panel.add(btnRegresar);

        add(panel);
    }
}
