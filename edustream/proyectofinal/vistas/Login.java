
package com.edustream.proyectofinal.vistas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login extends JFrame {

    // Atributos de la ventana
    private JLabel lblTitulo;
    private JLabel lblUsuario;
    private JLabel lblContrasena;

    private JTextField txtUsuario;
    private JPasswordField txtContrasena;

    private JButton btnIngresar;

    // Constructor
    public Login() {

        setTitle("Inicio de Sesion");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel principal
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        // Titulo
        lblTitulo = new JLabel("Inicio de Sesion");
        lblTitulo.setBounds(115, 20, 200, 30);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));

        // Usuario
        lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(50, 80, 100, 25);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(140, 80, 190, 25);

        // Contrasena
        lblContrasena = new JLabel("Contrasena:");
        lblContrasena.setBounds(50, 120, 100, 25);

        txtContrasena = new JPasswordField();
        txtContrasena.setBounds(140, 120, 190, 25);

        // Boton ingresar
        btnIngresar = new JButton("Ingresar");
        btnIngresar.setBounds(140, 180, 190, 30);

        // Evento del boton
        btnIngresar.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                ingresar();
            }
        });

        // Agregar componentes al panel
        panel.add(lblTitulo);
        panel.add(lblUsuario);
        panel.add(txtUsuario);
        panel.add(lblContrasena);
        panel.add(txtContrasena);
        panel.add(btnIngresar);

        add(panel);
    }

    // Metodo para ingresar
    private void ingresar() {

        String usuario = txtUsuario.getText().trim();
        String contrasena = new String(txtContrasena.getPassword());

        if (usuario.isEmpty() || contrasena.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Debe completar todos los campos");

        } else {

            // Ingreso del profesor
            if (usuario.equalsIgnoreCase("profesor")) {

                MenuProfesor ventana = new MenuProfesor("P001");
                ventana.setVisible(true);

            } else if (usuario.equalsIgnoreCase("profesor2")) {

                MenuProfesor ventana = new MenuProfesor("P002");
                ventana.setVisible(true);

            } else {

                // Ingreso del estudiante
                MenuEstudiante ventana = new MenuEstudiante(usuario);
                ventana.setVisible(true);
            }

            dispose();
        }
    }

    // Metodo principal
    public static void main(String[] args) {

        Login ventana = new Login();
        ventana.setVisible(true);
    }
}
