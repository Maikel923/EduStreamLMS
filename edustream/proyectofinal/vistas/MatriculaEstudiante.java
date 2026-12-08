
package com.edustream.proyectofinal.vistas;

import javax.swing.*;
import java.awt.*;

public class MatriculaEstudiante extends JFrame {

    private JLabel lblTitulo;
    private JLabel lblEstudiante;
    private JLabel lblDisponibles;
    private JLabel lblMatriculados;

    private JComboBox<String> cmbCursos;
    private JTextArea txtMatriculados;

    private JButton btnMatricular;
    private JButton btnRegresar;

    // Constructor
    public MatriculaEstudiante(String usuario) {

        setTitle("Matricula de Cursos");
        setSize(600, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        lblTitulo = new JLabel("Matricula de Cursos");
        lblTitulo.setBounds(170, 20, 300, 30);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));

        lblEstudiante = new JLabel("Estudiante: " + usuario);
        lblEstudiante.setBounds(40, 65, 400, 25);

        lblMatriculados = new JLabel("Cursos matriculados:");
        lblMatriculados.setBounds(40, 105, 300, 25);
        lblMatriculados.setFont(new Font("Arial", Font.BOLD, 14));

        txtMatriculados = new JTextArea();
        txtMatriculados.setEditable(false);

        JScrollPane scroll = new JScrollPane(txtMatriculados);
        scroll.setBounds(40, 135, 500, 100);

        lblDisponibles = new JLabel("Cursos disponibles:");
        lblDisponibles.setBounds(40, 250, 180, 25);

        cmbCursos = new JComboBox<>();
        cmbCursos.setBounds(190, 250, 350, 25);

        btnMatricular = new JButton("Matricular");
        btnMatricular.setBounds(100, 330, 150, 35);

        btnRegresar = new JButton("Regresar");
        btnRegresar.setBounds(300, 330, 150, 35);

        // Cargar informacion inicial
        actualizarCursos(usuario);

        // Accion matricular
        btnMatricular.addActionListener(new java.awt.event.ActionListener() {

            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {

                if (cmbCursos.getSelectedItem() == null) {

                    JOptionPane.showMessageDialog(null,
                            "No hay cursos disponibles.");

                } else {

                    String seleccion = cmbCursos.getSelectedItem().toString();

                    String idCurso = seleccion.substring(0, 4);

                    boolean resultado = CursosEstudiante.registrarMatricula(
                            usuario, idCurso);

                    if (resultado) {

                        JOptionPane.showMessageDialog(null,
                                "Matricula realizada correctamente.");

                        actualizarCursos(usuario);

                    } else {

                        JOptionPane.showMessageDialog(null,
                                "Este curso ya se encuentra matriculado.");
                    }
                }
            }
        });

        // Accion regresar
        btnRegresar.addActionListener(new java.awt.event.ActionListener() {

            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {

                MenuEstudiante ventana = new MenuEstudiante(usuario);
                ventana.setVisible(true);

                dispose();
            }
        });

        panel.add(lblTitulo);
        panel.add(lblEstudiante);
        panel.add(lblMatriculados);
        panel.add(scroll);
        panel.add(lblDisponibles);
        panel.add(cmbCursos);
        panel.add(btnMatricular);
        panel.add(btnRegresar);

        add(panel);
    }

    // Actualizar cursos disponibles y matriculados
    private void actualizarCursos(String usuario) {

        cmbCursos.removeAllItems();
        txtMatriculados.setText("");

        // Mostrar cursos matriculados
        for (String[] matricula : CursosEstudiante.matriculas) {

            if (matricula[0].equals(usuario)) {

                for (String[] curso : CursosEstudiante.cursos) {

                    if (curso[0].equals(matricula[1])) {

                        txtMatriculados.append(
                                curso[0] + " - " + curso[1] + "\n"
                        );
                    }
                }
            }
        }

        // Mostrar cursos disponibles
        for (String[] curso : CursosEstudiante.cursos) {

            if (!CursosEstudiante.estaMatriculado(usuario, curso[0])) {

                cmbCursos.addItem(curso[0] + " - " + curso[1]);
            }
        }

        // Desactivar matricula si no hay cursos
        btnMatricular.setEnabled(cmbCursos.getItemCount() > 0);

        if (cmbCursos.getItemCount() == 0) {

            cmbCursos.addItem("No hay cursos disponibles");
        }
    }
}
