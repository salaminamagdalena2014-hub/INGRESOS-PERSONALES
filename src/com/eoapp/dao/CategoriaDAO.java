package com.eoapp.dao;

import com.eoapp.conexion.ConexionBaseDatos;
import com.eoapp.modelo.Categoria;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase CategoriaDAO
 * Implementa las operaciones CRUD para la entidad Categoria
 * usando JDBC para la comunicación con MySQL.
 *
 * @author [Tu Nombre]
 * @version 1.0
 */
public class CategoriaDAO {

    private final Connection conexion;

    public CategoriaDAO() {
        this.conexion = ConexionBaseDatos.obtenerInstancia().obtenerConexion();
    }

    // ─────────────────────────────────────────────
    // INSERTAR
    // ─────────────────────────────────────────────

    /**
     * Inserta una nueva categoría en la base de datos.
     *
     * @param categoria objeto Categoria a insertar
     * @return true si se insertó correctamente, false en caso contrario
     */
    public boolean insertarCategoria(Categoria categoria) {
        String sql = "INSERT INTO categorias (nombre, descripcion) VALUES (?, ?)";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, categoria.getNombre());
            ps.setString(2, categoria.getDescripcion());
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("[ERROR] insertarCategoria: " + e.getMessage());
            return false;
        }
    }

    // ─────────────────────────────────────────────
    // CONSULTAR TODAS
    // ─────────────────────────────────────────────

    /**
     * Retorna la lista completa de categorías registradas.
     *
     * @return lista de objetos Categoria
     */
    public List<Categoria> consultarTodasLasCategorias() {
        List<Categoria> listaCategorias = new ArrayList<>();
        String sql = "SELECT id_categoria, nombre, descripcion FROM categorias ORDER BY nombre";
        try (Statement stmt = conexion.createStatement();
             ResultSet rs   = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Categoria categoria = new Categoria(
                    rs.getInt("id_categoria"),
                    rs.getString("nombre"),
                    rs.getString("descripcion")
                );
                listaCategorias.add(categoria);
            }
        } catch (SQLException e) {
            System.err.println("[ERROR] consultarTodasLasCategorias: " + e.getMessage());
        }
        return listaCategorias;
    }

    // ─────────────────────────────────────────────
    // CONSULTAR POR ID
    // ─────────────────────────────────────────────

    /**
     * Busca y retorna una categoría por su ID.
     *
     * @param idCategoria identificador único de la categoría
     * @return objeto Categoria encontrado o null si no existe
     */
    public Categoria consultarCategoriaPorId(int idCategoria) {
        String sql = "SELECT id_categoria, nombre, descripcion FROM categorias WHERE id_categoria = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idCategoria);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Categoria(
                        rs.getInt("id_categoria"),
                        rs.getString("nombre"),
                        rs.getString("descripcion")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("[ERROR] consultarCategoriaPorId: " + e.getMessage());
        }
        return null;
    }

    // ─────────────────────────────────────────────
    // ACTUALIZAR
    // ─────────────────────────────────────────────

    /**
     * Actualiza los datos de una categoría existente.
     *
     * @param categoria objeto Categoria con los datos actualizados
     * @return true si se actualizó correctamente
     */
    public boolean actualizarCategoria(Categoria categoria) {
        String sql = "UPDATE categorias SET nombre = ?, descripcion = ? WHERE id_categoria = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, categoria.getNombre());
            ps.setString(2, categoria.getDescripcion());
            ps.setInt(3, categoria.getIdCategoria());
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("[ERROR] actualizarCategoria: " + e.getMessage());
            return false;
        }
    }

    // ─────────────────────────────────────────────
    // ELIMINAR
    // ─────────────────────────────────────────────

    /**
     * Elimina una categoría de la base de datos por su ID.
     *
     * @param idCategoria identificador de la categoría a eliminar
     * @return true si se eliminó correctamente
     */
    public boolean eliminarCategoria(int idCategoria) {
        String sql = "DELETE FROM categorias WHERE id_categoria = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idCategoria);
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("[ERROR] eliminarCategoria: " + e.getMessage());
            return false;
        }
    }
}
