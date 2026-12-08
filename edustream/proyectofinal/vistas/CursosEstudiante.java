
package com.edustream.proyectofinal.vistas;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class CursosEstudiante extends JFrame {

    // Lista compartida de cursos
    public static ArrayList<String[]> cursos = new ArrayList<>();

    // Lista compartida de matriculas
    public static ArrayList<String[]> matriculas = new ArrayList<>();

    // Datos iniciales
    static {

        cursos.add(new String[]{"C001", "Programacion I", "P001", "Carlos Rodriguez"});
        cursos.add(new String[]{"C002", "Base de Datos", "P002", "Maria Fernandez"});
        cursos.add(new String[]{"C003", "Programacion II", "P001", "Carlos Rodriguez"});
    }

    // Atributos de la ventana
    private JLabel lblTitulo;
    private JLabel lblBienvenida;
    private JTextArea txtCursos;
    private JButton btnRegresar;

    // Constructor
    public CursosEstudiante(String usuario) {

        setTitle("Cursos Existentes");
        setSize(650, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel principal
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        // Titulo
        lblTitulo = new JLabel("Cursos Existentes");
        lblTitulo.setBounds(210, 20, 300, 30);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));

        // Bienvenida
        lblBienvenida = new JLabel("Estudiante: " + usuario);
        lblBienvenida.setBounds(40, 65, 400, 25);

        // Lista de cursos
        txtCursos = new JTextArea();
        txtCursos.setEditable(false);
        txtCursos.setFont(new Font("Arial", Font.PLAIN, 14));
        txtCursos.setBackground(new Color(245, 245, 245));

        JScrollPane scroll = new JScrollPane(txtCursos);
        scroll.setBounds(40, 105, 550, 230);

        // Mostrar cursos
        actualizarCursos(usuario);

        // Boton regresar
        btnRegresar = new JButton("Regresar");
        btnRegresar.setBounds(245, 355, 140, 30);

        btnRegresar.addActionListener(new java.awt.event.ActionListener() {

            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {

                MenuEstudiante ventana = new MenuEstudiante(usuario);
                ventana.setVisible(true);

                dispose();
            }
        });

        // Agregar componentes
        panel.add(lblTitulo);
        panel.add(lblBienvenida);
        panel.add(scroll);
        panel.add(btnRegresar);

        add(panel);
    }

    // Mostrar cursos y su estado
    private void actualizarCursos(String usuario) {

        txtCursos.setText("");

        if (cursos.isEmpty()) {
            txtCursos.setText("No existen cursos registrados.");
            return;
        }

        for (String[] curso : cursos) {

            String estado = "DISPONIBLE";

            if (estaMatriculado(usuario, curso[0])) {
                estado = "MATRICULADO";
            }

            txtCursos.append(
                    "ID: " + curso[0] + "\n"
                    + "Curso: " + curso[1] + "\n"
                    + "Profesor: " + curso[3] + "\n"
                    + "ID del profesor: " + curso[2] + "\n"
                    + "Estado: " + estado + "\n"
                    + "------------------------------------------\n"
            );
        }
    }

    // Comprobar si el estudiante ya esta matriculado
    public static boolean estaMatriculado(String usuario, String idCurso) {

        for (String[] matricula : matriculas) {

            if (matricula[0].equals(usuario)
                    && matricula[1].equals(idCurso)) {

                return true;
            }
        }

        return false;
    }

    // Registrar una matricula
    public static boolean registrarMatricula(String usuario, String idCurso) {

        if (estaMatriculado(usuario, idCurso)) {
            return false;
        }

        matriculas.add(new String[]{usuario, idCurso});

        return true;
    }
}
