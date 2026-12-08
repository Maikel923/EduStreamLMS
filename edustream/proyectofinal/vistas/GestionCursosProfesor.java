
package com.edustream.proyectofinal.vistas;

import javax.swing.*;
import java.awt.*;

public class GestionCursosProfesor extends JFrame {

    private DefaultListModel<String> modeloCursos;
    private JList<String> listaCursos;

    private String idProfesor;
    private String nombreProfesor;

    // Constructor
    public GestionCursosProfesor() {
        this("P001");
    }

    public GestionCursosProfesor(String idProfesor) {

        this.idProfesor = idProfesor;

        if (idProfesor.equals("P001")) {
            nombreProfesor = "Carlos Rodriguez";
        } else {
            nombreProfesor = "Maria Fernandez";
        }

        setTitle("Gestionar cursos");
        setSize(500, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        JLabel titulo = new JLabel("Mis cursos");
        titulo.setBounds(180, 20, 250, 30);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(titulo);

        JLabel lblProfesor = new JLabel(
                "Profesor: " + nombreProfesor + " (" + idProfesor + ")"
        );
        lblProfesor.setBounds(70, 55, 400, 25);
        panel.add(lblProfesor);

        // Lista de cursos
        modeloCursos = new DefaultListModel<>();

        actualizarLista();

        listaCursos = new JList<>(modeloCursos);

        JScrollPane desplazamiento = new JScrollPane(listaCursos);
        desplazamiento.setBounds(70, 90, 350, 160);
        panel.add(desplazamiento);

        // Boton agregar
        JButton btnAgregar = new JButton("Agregar curso");
        btnAgregar.setBounds(70, 275, 150, 35);
        panel.add(btnAgregar);

        // Boton eliminar
        JButton btnEliminar = new JButton("Eliminar curso");
        btnEliminar.setBounds(250, 275, 150, 35);
        panel.add(btnEliminar);

        // Boton regresar
        JButton btnRegresar = new JButton("Regresar");
        btnRegresar.setBounds(170, 330, 140, 35);
        panel.add(btnRegresar);

        // Agregar curso
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {

            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {

                String nombreCurso = JOptionPane.showInputDialog(
                        null, "Ingrese el nombre del curso:");

                if (nombreCurso != null && !nombreCurso.trim().isEmpty()) {

                    String idCurso = "C" +
                            String.format("%03d",
                                    CursosEstudiante.cursos.size() + 1);

                    CursosEstudiante.cursos.add(new String[]{
                        idCurso,
                        nombreCurso,
                        idProfesor,
                        nombreProfesor
                    });

                    actualizarLista();

                    JOptionPane.showMessageDialog(null,
                            "Curso agregado correctamente.");
                }
            }
        });

        // Eliminar curso
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {

            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {

                int seleccionado = listaCursos.getSelectedIndex();

                if (seleccionado != -1) {

                    String cursoSeleccionado = modeloCursos.get(seleccionado);
                    String idCurso = cursoSeleccionado.substring(0, 4);

                    int respuesta = JOptionPane.showConfirmDialog(
                            null,
                            "¿Desea eliminar este curso?",
                            "Confirmar",
                            JOptionPane.YES_NO_OPTION
                    );

                    if (respuesta == JOptionPane.YES_OPTION) {

                        for (int i = 0;
                                i < CursosEstudiante.cursos.size(); i++) {

                            if (CursosEstudiante.cursos.get(i)[0]
                                    .equals(idCurso)
                                    && CursosEstudiante.cursos.get(i)[2]
                                            .equals(idProfesor)) {

                                CursosEstudiante.cursos.remove(i);
                                break;
                            }
                        }

                        actualizarLista();
                    }

                } else {

                    JOptionPane.showMessageDialog(null,
                            "Seleccione un curso para eliminar.");
                }
            }
        });

        // Regresar
        btnRegresar.addActionListener(new java.awt.event.ActionListener() {

            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {

                MenuProfesor ventana = new MenuProfesor(idProfesor);
                ventana.setVisible(true);

                dispose();
            }
        });

        add(panel);
    }

    // Actualizar lista del profesor
    private void actualizarLista() {

        modeloCursos.clear();

        for (String[] curso : CursosEstudiante.cursos) {

            if (curso[2].equals(idProfesor)) {

                modeloCursos.addElement(
                        curso[0] + " - " + curso[1]
                );
            }
        }
    }
}
