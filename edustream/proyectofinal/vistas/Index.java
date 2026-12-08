package com.edustream.proyectofinal.vistas;

import javax.swing.*;
import java.awt.*;

public class Index extends JFrame {

    private JLabel lblTitulo;
    private JLabel lblMensaje;
    private JButton btnCerrarSesion;

    public Index(String usuario) {

        setTitle("Pagina Principal");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        lblTitulo = new JLabel("Pagina Principal");
        lblTitulo.setBounds(190, 50, 250, 35);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));

        lblMensaje = new JLabel("Bienvenido, " + usuario);
        lblMensaje.setBounds(190, 120, 300, 30);
        lblMensaje.setFont(new Font("Arial", Font.PLAIN, 18));

        btnCerrarSesion = new JButton("Cerrar Sesion");
        btnCerrarSesion.setBounds(210, 220, 150, 35);

        btnCerrarSesion.addActionListener(e -> {

            Login ventana = new Login();
            ventana.setVisible(true);

            this.dispose();

        });

        panel.add(lblTitulo);
        panel.add(lblMensaje);
        panel.add(btnCerrarSesion);

        add(panel);
    }
}