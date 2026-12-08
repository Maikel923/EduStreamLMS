package com.edustream.edustream;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.security.MessageDigest;
import java.nio.charset.StandardCharsets;

public class UsuarioDAO {

    private String convertirMD5(String texto) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hash = md.digest(texto.getBytes(StandardCharsets.UTF_8));
            StringBuilder resultado = new StringBuilder();

            for (byte b : hash) {
                resultado.append(String.format("%02x", b));
            }
            return resultado.toString();
        } catch (Exception e) {
            throw new RuntimeException("No se pudo convertir la contraseña.", e);
        }
    }

    public Usuario validarLogin(String email, String password) {

        String passwordMD5 = convertirMD5(password);

        String sql = "SELECT * FROM usuarios WHERE correo = ? AND contrasena = ?";

        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, passwordMD5);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String rol = rs.getString("tipo_usuario");

                Usuario usuario;

                if (rol.equalsIgnoreCase("ESTUDIANTE")) {
                    usuario = new Estudiante();
                } else if (rol.equalsIgnoreCase("PROFESOR")) {
                    usuario = new Profesor();
                } else {
                    throw new SQLException("Tipo de usuario no reconocido");
                }

                usuario.setId(rs.getInt("id_usuario"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setEmail(rs.getString("correo"));
                usuario.setRol(rol);

                return usuario;
            }

        } catch (SQLException e) {
            System.out.println("Error al validar usuario: " + e.getMessage());
        }

        return null;
    }

    public ArrayList<Usuario> listarUsuarios() {

        ArrayList<Usuario> lista = new ArrayList<>();

        String sql = "SELECT * FROM usuarios";

        try (Connection conn = Conexion.getConexion(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                String rol = rs.getString("tipo_usuario");

                Usuario usuario;

                if (rol.equalsIgnoreCase("ESTUDIANTE")) {
                    usuario = new Estudiante();
                } else if (rol.equalsIgnoreCase("PROFESOR")) {
                    usuario = new Profesor();
                } else {
                    throw new SQLException("Tipo de usuario no reconocido");
                }

                usuario.setId(rs.getInt("id_usuario"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setEmail(rs.getString("correo"));
                usuario.setRol(rol);

                lista.add(usuario);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar usuarios: " + e.getMessage());
        }

        return lista;
    }
}
