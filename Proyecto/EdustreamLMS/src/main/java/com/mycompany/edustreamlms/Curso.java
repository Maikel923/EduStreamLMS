/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.edustreamlms;

/**
 *
 * @author toty1
 */
public class Curso {

    private int idCurso;
    private String nombre;
    private String descripcion;
    private int idProfesor;
    private String nombreProfesor;

    public Curso() {
    }

    public Curso(int idCurso, String nombreCurso, String descripcion, int idProfesor) {
        this.idCurso = idCurso;
        this.nombre = nombreCurso;
        this.descripcion = descripcion;
        this.idProfesor = idProfesor;
    }
    
    public Curso(int idCurso, String nombre, String descripcion, int idProfesor, String nombreProfesor) {
        this.idCurso = idCurso;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.idProfesor = idProfesor;
        this.nombreProfesor = nombreProfesor;
    }

   public int getIdCurso() { return idCurso; }
    public void setIdCurso(int idCurso) { this.idCurso = idCurso; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public int getIdProfesor() { return idProfesor; }
    public void setIdProfesor(int idProfesor) { this.idProfesor = idProfesor; }

    public String getNombreProfesor() { return nombreProfesor; }
    public void setNombreProfesor(String nombreProfesor) { this.nombreProfesor = nombreProfesor; }
    
    @Override
    public String toString() {
        String prof = (nombreProfesor != null) ? nombreProfesor : "ID " + idProfesor;
        return "ID: " + idCurso + " | " + nombre + " | Prof: " + prof + " (ID: " + idProfesor + ")";
    }
}
