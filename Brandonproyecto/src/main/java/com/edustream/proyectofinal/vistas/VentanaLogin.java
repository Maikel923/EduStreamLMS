package com.edustream.proyectofinal.vistas;

import com.edustream.edustream.Usuario;
import com.edustream.edustream.UsuarioDAO;
import javax.swing.*;
import java.awt.*;
import com.mycompany.edustreamlms.seguridad.Sesion;

public class VentanaLogin extends JFrame {

    private JTextField txtCorreo;
    private JPasswordField txtContrasena;
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final Sesion sesion = new Sesion();

    public VentanaLogin() {
        setTitle("EduStream - Inicio de sesión");
        setSize(400, 280);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridLayout(5, 1, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 35, 20, 35));

        JLabel titulo = new JLabel("Iniciar sesión en EduStream", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));

        txtCorreo = new JTextField();
        txtContrasena = new JPasswordField();

        JButton btnIngresar = new JButton("Ingresar");
        btnIngresar.addActionListener(e -> ingresar());
        txtContrasena.addActionListener(e -> ingresar());

        panel.add(titulo);
        panel.add(new JLabel("Correo electrónico:"));
        panel.add(txtCorreo);
        panel.add(new JLabel("Contraseña:"));
        panel.add(txtContrasena);

        add(panel, BorderLayout.CENTER);
        add(btnIngresar, BorderLayout.SOUTH);
    }

    private void ingresar() {
        String correo = txtCorreo.getText().trim();
        String contrasena = new String(txtContrasena.getPassword());

        if (correo.isEmpty() || contrasena.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete el correo y la contraseña.");
            return;
        }

        Usuario usuario = usuarioDAO.validarLogin(correo, contrasena);

        if (usuario == null) {
            JOptionPane.showMessageDialog(this,
                    "Correo o contraseña incorrectos, o no fue posible conectar con la base de datos.");
            return;
        }
        
        sesion.iniciarSesion(usuario);

        new MenuPrincipal(usuario).setVisible(true);
        dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaLogin().setVisible(true));
    }
}
