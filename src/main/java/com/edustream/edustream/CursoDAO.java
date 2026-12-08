
package com.edustream.edustream;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class CursoDAO {

    public boolean registrarCurso(Curso curso) {

        String sql = "INSERT INTO cursos "
                + "(nombre, descripcion, id_profesor) "
                + "VALUES (?, ?, ?)";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, curso.getNombre());
            ps.setString(2, curso.getDescripcion());
            ps.setInt(3, curso.getIdProfesor());

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {
            System.out.println("Error al registrar curso: " + e.getMessage());
            return false;
        }
    }

    // Lista todos los cursos junto con el nombre del profesor.
    public ArrayList<Curso> listarCursos() {

        ArrayList<Curso> lista = new ArrayList<>();

        String sql = "SELECT c.*, u.nombre AS nombre_profesor "
                + "FROM cursos c "
                + "LEFT JOIN usuarios u ON c.id_profesor = u.id_usuario";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Curso curso = new Curso();

                curso.setIdCurso(rs.getInt("id_curso"));
                curso.setNombre(rs.getString("nombre"));
                curso.setDescripcion(rs.getString("descripcion"));
                curso.setIdProfesor(rs.getInt("id_profesor"));
                curso.setNombreProfesor(rs.getString("nombre_profesor"));

                lista.add(curso);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar cursos: " + e.getMessage());
        }

        return lista;
    }

    // Lista solamente los cursos que pertenecen a un profesor.
    public ArrayList<Curso> listarCursosPorProfesor(int idProfesor) {

        ArrayList<Curso> lista = new ArrayList<>();

        String sql = "SELECT c.*, u.nombre AS nombre_profesor "
                + "FROM cursos c "
                + "INNER JOIN usuarios u ON c.id_profesor = u.id_usuario "
                + "WHERE c.id_profesor = ?";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idProfesor);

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
            System.out.println("Error al listar cursos del profesor: " + e.getMessage());
        }

        return lista;
    }

    // Modifica un curso perteneciente al profesor.
    public boolean actualizarCurso(Curso curso) {

        String sql = "UPDATE cursos SET nombre = ?, descripcion = ? "
                + "WHERE id_curso = ? AND id_profesor = ?";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, curso.getNombre());
            ps.setString(2, curso.getDescripcion());
            ps.setInt(3, curso.getIdCurso());
            ps.setInt(4, curso.getIdProfesor());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al modificar curso: " + e.getMessage());
            return false;
        }
    }

    // Elimina un curso perteneciente al profesor.
    public boolean eliminarCurso(int idCurso, int idProfesor) {

        String sql = "DELETE FROM cursos "
                + "WHERE id_curso = ? AND id_profesor = ?";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idCurso);
            ps.setInt(2, idProfesor);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar curso: " + e.getMessage());
            return false;
        }
    }
}
