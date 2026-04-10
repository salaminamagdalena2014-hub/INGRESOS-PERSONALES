package com.eoapp.dao;

import com.eoapp.conexion.ConexionBaseDatos;
import com.eoapp.modelo.Usuario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase UsuarioDAO
 * Implementa las operaciones CRUD para la entidad Usuario
 * usando JDBC para la comunicación con MySQL.
 *
 * @author [Tu Nombre]
 * @version 1.0
 */
public class UsuarioDAO {

    private final Connection conexion;

    public UsuarioDAO() {
        this.conexion = ConexionBaseDatos.obtenerInstancia().obtenerConexion();
    }

    // ─────────────────────────────────────────────
    // INSERTAR
    // ─────────────────────────────────────────────

    /**
     * Registra un nuevo usuario en la base de datos.
     *
     * @param usuario objeto Usuario a insertar
     * @return true si se insertó correctamente
     */
    public boolean insertarUsuario(Usuario usuario) {
        String sql = "INSERT INTO usuarios (nombre, apellido, correo, contrasena) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getApellido());
            ps.setString(3, usuario.getCorreo());
            ps.setString(4, usuario.getContrasena());
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("[ERROR] insertarUsuario: " + e.getMessage());
            return false;
        }
    }

    // ─────────────────────────────────────────────
    // CONSULTAR TODOS
    // ─────────────────────────────────────────────

    /**
     * Retorna la lista completa de usuarios registrados.
     *
     * @return lista de objetos Usuario
     */
    public List<Usuario> consultarTodosLosUsuarios() {
        List<Usuario> listaUsuarios = new ArrayList<>();
        String sql = "SELECT id_usuario, nombre, apellido, correo, contrasena FROM usuarios ORDER BY apellido";
        try (Statement stmt = conexion.createStatement();
             ResultSet rs   = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Usuario usuario = new Usuario(
                    rs.getInt("id_usuario"),
                    rs.getString("nombre"),
                    rs.getString("apellido"),
                    rs.getString("correo"),
                    rs.getString("contrasena")
                );
                listaUsuarios.add(usuario);
            }
        } catch (SQLException e) {
            System.err.println("[ERROR] consultarTodosLosUsuarios: " + e.getMessage());
        }
        return listaUsuarios;
    }

    // ─────────────────────────────────────────────
    // CONSULTAR POR ID
    // ─────────────────────────────────────────────

    /**
     * Busca y retorna un usuario por su ID.
     *
     * @param idUsuario identificador único del usuario
     * @return objeto Usuario encontrado o null si no existe
     */
    public Usuario consultarUsuarioPorId(int idUsuario) {
        String sql = "SELECT id_usuario, nombre, apellido, correo, contrasena FROM usuarios WHERE id_usuario = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Usuario(
                        rs.getInt("id_usuario"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("correo"),
                        rs.getString("contrasena")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("[ERROR] consultarUsuarioPorId: " + e.getMessage());
        }
        return null;
    }

    /**
     * Valida las credenciales de un usuario para autenticación.
     *
     * @param correo     correo electrónico del usuario
     * @param contrasena contraseña del usuario
     * @return objeto Usuario autenticado o null si las credenciales son incorrectas
     */
    public Usuario autenticarUsuario(String correo, String contrasena) {
        String sql = "SELECT id_usuario, nombre, apellido, correo, contrasena FROM usuarios WHERE correo = ? AND contrasena = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, correo);
            ps.setString(2, contrasena);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Usuario(
                        rs.getInt("id_usuario"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("correo"),
                        rs.getString("contrasena")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("[ERROR] autenticarUsuario: " + e.getMessage());
        }
        return null;
    }

    // ─────────────────────────────────────────────
    // ACTUALIZAR
    // ─────────────────────────────────────────────

    /**
     * Actualiza los datos de un usuario existente.
     *
     * @param usuario objeto Usuario con los datos actualizados
     * @return true si se actualizó correctamente
     */
    public boolean actualizarUsuario(Usuario usuario) {
        String sql = "UPDATE usuarios SET nombre = ?, apellido = ?, correo = ?, contrasena = ? WHERE id_usuario = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getApellido());
            ps.setString(3, usuario.getCorreo());
            ps.setString(4, usuario.getContrasena());
            ps.setInt(5, usuario.getIdUsuario());
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("[ERROR] actualizarUsuario: " + e.getMessage());
            return false;
        }
    }

    // ─────────────────────────────────────────────
    // ELIMINAR
    // ─────────────────────────────────────────────

    /**
     * Elimina un usuario de la base de datos por su ID.
     *
     * @param idUsuario identificador del usuario a eliminar
     * @return true si se eliminó correctamente
     */
    public boolean eliminarUsuario(int idUsuario) {
        String sql = "DELETE FROM usuarios WHERE id_usuario = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("[ERROR] eliminarUsuario: " + e.getMessage());
            return false;
        }
    }
}
