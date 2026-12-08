
package com.edustream.edustream;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class InscripcionDAO {

    public boolean registrarInscripcion(int idEstudiante, int idCurso)
            throws SQLException, InscripcionDuplicadaException {

        String consulta = "SELECT * FROM inscripciones "
                + "WHERE id_estudiante = ? AND id_curso = ?";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(consulta)) {

            ps.setInt(1, idEstudiante);
            ps.setInt(2, idCurso);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                throw new InscripcionDuplicadaException(
                        "El estudiante ya esta inscrito en este curso."
                );
            }
        }

        String sql = "INSERT INTO inscripciones "
                + "(id_estudiante, id_curso, fecha_inscripcion) "
                + "VALUES (?, ?, ?)";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idEstudiante);
            ps.setInt(2, idCurso);
            ps.setDate(3, new java.sql.Date(System.currentTimeMillis()));

            ps.executeUpdate();

            return true;
        }
    }

    public ArrayList<Integer> listarPorEstudiante(int idEstudiante) {

        ArrayList<Integer> lista = new ArrayList<>();

        String sql = "SELECT id_curso FROM inscripciones "
                + "WHERE id_estudiante = ?";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idEstudiante);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                lista.add(rs.getInt("id_curso"));
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar inscripciones: "
                    + e.getMessage());
        }

        return lista;
    }

    // Lista los cursos en los que el estudiante NO está matriculado.
    public ArrayList<Curso> listarCursosNoInscritos(int idEstudiante) {

        ArrayList<Curso> lista = new ArrayList<>();

        String sql = "SELECT c.*, u.nombre AS nombre_profesor "
                + "FROM cursos c "
                + "LEFT JOIN usuarios u ON c.id_profesor = u.id_usuario "
                + "WHERE NOT EXISTS ("
                + "SELECT 1 FROM inscripciones i "
                + "WHERE i.id_curso = c.id_curso "
                + "AND i.id_estudiante = ?)";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idEstudiante);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Curso curso = new Curso();

                    curso.setIdCurso(rs.getInt("id_curso"));
                    curso.setNombre(rs.getString("nombre"));
                    curso.setDescripcion(rs.getString("descripcion"));
                    curso.setIdProfesor(rs.getInt("id_profesor"));
                    curso.setNombreProfesor(rs.getString("nombre_profesor"));

                    lista.add(curso);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar cursos disponibles: "
                    + e.getMessage());
        }

        return lista;
    }

    // Lista los cursos en los que el estudiante SÍ está matriculado.
    public ArrayList<Curso> listarCursosInscritos(int idEstudiante) {

        ArrayList<Curso> lista = new ArrayList<>();

        String sql = "SELECT c.*, u.nombre AS nombre_profesor "
                + "FROM cursos c "
                + "INNER JOIN inscripciones i ON c.id_curso = i.id_curso "
                + "LEFT JOIN usuarios u ON c.id_profesor = u.id_usuario "
                + "WHERE i.id_estudiante = ?";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idEstudiante);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Curso curso = new Curso();

                    curso.setIdCurso(rs.getInt("id_curso"));
                    curso.setNombre(rs.getString("nombre"));
                    curso.setDescripcion(rs.getString("descripcion"));
                    curso.setIdProfesor(rs.getInt("id_profesor"));
                    curso.setNombreProfesor(rs.getString("nombre_profesor"));

                    lista.add(curso);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar cursos matriculados: "
                    + e.getMessage());
        }

        return lista;
    }

    public ArrayList<Estudiante> listarEstudiantesPorCurso(int idCurso)
            throws SQLException {

        ArrayList<Estudiante> lista = new ArrayList<>();

        String sql = "SELECT u.id_usuario, u.nombre, u.correo, e.carnet "
                + "FROM inscripciones i "
                + "INNER JOIN estudiantes e ON i.id_estudiante = e.id_usuario "
                + "INNER JOIN usuarios u ON e.id_usuario = u.id_usuario "
                + "WHERE i.id_curso = ? "
                + "ORDER BY u.nombre";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idCurso);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Estudiante estudiante = new Estudiante();

                    estudiante.setId(rs.getInt("id_usuario"));
                    estudiante.setNombre(rs.getString("nombre"));
                    estudiante.setEmail(rs.getString("correo"));
                    estudiante.setCarnet(rs.getString("carnet"));

                    lista.add(estudiante);
                }
            }
        }

        return lista;
    }

    // Cancela solamente la matrícula del estudiante en ese curso.
    public boolean cancelarInscripcion(int idEstudiante, int idCurso)
            throws SQLException {

        String sql = "DELETE FROM inscripciones "
                + "WHERE id_estudiante = ? AND id_curso = ?";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idEstudiante);
            ps.setInt(2, idCurso);

            return ps.executeUpdate() > 0;
        }
    }
}
