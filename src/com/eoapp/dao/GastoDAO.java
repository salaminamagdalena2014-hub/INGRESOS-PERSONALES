package com.eoapp.dao;

import com.eoapp.conexion.ConexionBaseDatos;
import com.eoapp.modelo.Gasto;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase GastoDAO
 * Implementa las operaciones CRUD para la entidad Gasto
 * usando JDBC para la comunicación con MySQL.
 *
 * @author [Tu Nombre]
 * @version 1.0
 */
public class GastoDAO {

    private final Connection conexion;

    public GastoDAO() {
        this.conexion = ConexionBaseDatos.obtenerInstancia().obtenerConexion();
    }

    // ─────────────────────────────────────────────
    // INSERTAR
    // ─────────────────────────────────────────────

    /**
     * Registra un nuevo gasto en la base de datos.
     *
     * @param gasto objeto Gasto a insertar
     * @return true si se insertó correctamente
     */
    public boolean insertarGasto(Gasto gasto) {
        String sql = "INSERT INTO gastos (id_usuario, id_categoria, descripcion, monto, fecha_gasto) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1,    gasto.getIdUsuario());
            ps.setInt(2,    gasto.getIdCategoria());
            ps.setString(3, gasto.getDescripcion());
            ps.setBigDecimal(4, gasto.getMonto());
            ps.setDate(5,   Date.valueOf(gasto.getFechaGasto()));
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("[ERROR] insertarGasto: " + e.getMessage());
            return false;
        }
    }

    // ─────────────────────────────────────────────
    // CONSULTAR TODOS (con JOIN a categorias)
    // ─────────────────────────────────────────────

    /**
     * Retorna todos los gastos de un usuario, incluyendo el nombre de la categoría.
     *
     * @param idUsuario identificador del usuario
     * @return lista de gastos del usuario
     */
    public List<Gasto> consultarGastosPorUsuario(int idUsuario) {
        List<Gasto> listaGastos = new ArrayList<>();
        String sql = """
                SELECT g.id_gasto, g.id_usuario, g.id_categoria,
                       c.nombre AS nombre_categoria,
                       g.descripcion, g.monto, g.fecha_gasto
                FROM gastos g
                INNER JOIN categorias c ON g.id_categoria = c.id_categoria
                WHERE g.id_usuario = ?
                ORDER BY g.fecha_gasto DESC
                """;
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Gasto gasto = mapearGasto(rs);
                    listaGastos.add(gasto);
                }
            }
        } catch (SQLException e) {
            System.err.println("[ERROR] consultarGastosPorUsuario: " + e.getMessage());
        }
        return listaGastos;
    }

    /**
     * Retorna todos los gastos registrados en el sistema.
     *
     * @return lista completa de gastos
     */
    public List<Gasto> consultarTodosLosGastos() {
        List<Gasto> listaGastos = new ArrayList<>();
        String sql = """
                SELECT g.id_gasto, g.id_usuario, g.id_categoria,
                       c.nombre AS nombre_categoria,
                       g.descripcion, g.monto, g.fecha_gasto
                FROM gastos g
                INNER JOIN categorias c ON g.id_categoria = c.id_categoria
                ORDER BY g.fecha_gasto DESC
                """;
        try (Statement stmt = conexion.createStatement();
             ResultSet rs   = stmt.executeQuery(sql)) {
            while (rs.next()) {
                listaGastos.add(mapearGasto(rs));
            }
        } catch (SQLException e) {
            System.err.println("[ERROR] consultarTodosLosGastos: " + e.getMessage());
        }
        return listaGastos;
    }

    // ─────────────────────────────────────────────
    // CONSULTAR POR ID
    // ─────────────────────────────────────────────

    /**
     * Busca y retorna un gasto específico por su ID.
     *
     * @param idGasto identificador único del gasto
     * @return objeto Gasto encontrado o null si no existe
     */
    public Gasto consultarGastoPorId(int idGasto) {
        String sql = """
                SELECT g.id_gasto, g.id_usuario, g.id_categoria,
                       c.nombre AS nombre_categoria,
                       g.descripcion, g.monto, g.fecha_gasto
                FROM gastos g
                INNER JOIN categorias c ON g.id_categoria = c.id_categoria
                WHERE g.id_gasto = ?
                """;
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idGasto);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearGasto(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("[ERROR] consultarGastoPorId: " + e.getMessage());
        }
        return null;
    }

    /**
     * Consulta gastos filtrando por categoría y usuario.
     *
     * @param idUsuario   identificador del usuario
     * @param idCategoria identificador de la categoría
     * @return lista de gastos filtrados
     */
    public List<Gasto> consultarGastosPorCategoria(int idUsuario, int idCategoria) {
        List<Gasto> listaGastos = new ArrayList<>();
        String sql = """
                SELECT g.id_gasto, g.id_usuario, g.id_categoria,
                       c.nombre AS nombre_categoria,
                       g.descripcion, g.monto, g.fecha_gasto
                FROM gastos g
                INNER JOIN categorias c ON g.id_categoria = c.id_categoria
                WHERE g.id_usuario = ? AND g.id_categoria = ?
                ORDER BY g.fecha_gasto DESC
                """;
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            ps.setInt(2, idCategoria);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    listaGastos.add(mapearGasto(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("[ERROR] consultarGastosPorCategoria: " + e.getMessage());
        }
        return listaGastos;
    }

    /**
     * Calcula el total de gastos de un usuario en el mes actual.
     *
     * @param idUsuario identificador del usuario
     * @return suma total de gastos del mes
     */
    public BigDecimal calcularTotalGastosMensuales(int idUsuario) {
        String sql = """
                SELECT COALESCE(SUM(monto), 0) AS total
                FROM gastos
                WHERE id_usuario = ?
                  AND MONTH(fecha_gasto) = MONTH(CURDATE())
                  AND YEAR(fecha_gasto)  = YEAR(CURDATE())
                """;
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getBigDecimal("total");
                }
            }
        } catch (SQLException e) {
            System.err.println("[ERROR] calcularTotalGastosMensuales: " + e.getMessage());
        }
        return BigDecimal.ZERO;
    }

    // ─────────────────────────────────────────────
    // ACTUALIZAR
    // ─────────────────────────────────────────────

    /**
     * Actualiza los datos de un gasto existente.
     *
     * @param gasto objeto Gasto con los datos actualizados
     * @return true si se actualizó correctamente
     */
    public boolean actualizarGasto(Gasto gasto) {
        String sql = "UPDATE gastos SET id_categoria = ?, descripcion = ?, monto = ?, fecha_gasto = ? WHERE id_gasto = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1,    gasto.getIdCategoria());
            ps.setString(2, gasto.getDescripcion());
            ps.setBigDecimal(3, gasto.getMonto());
            ps.setDate(4,   Date.valueOf(gasto.getFechaGasto()));
            ps.setInt(5,    gasto.getIdGasto());
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("[ERROR] actualizarGasto: " + e.getMessage());
            return false;
        }
    }

    // ─────────────────────────────────────────────
    // ELIMINAR
    // ─────────────────────────────────────────────

    /**
     * Elimina un gasto de la base de datos por su ID.
     *
     * @param idGasto identificador del gasto a eliminar
     * @return true si se eliminó correctamente
     */
    public boolean eliminarGasto(int idGasto) {
        String sql = "DELETE FROM gastos WHERE id_gasto = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, idGasto);
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("[ERROR] eliminarGasto: " + e.getMessage());
            return false;
        }
    }

    // ─────────────────────────────────────────────
    // MÉTODO AUXILIAR
    // ─────────────────────────────────────────────

    /**
     * Mapea una fila del ResultSet a un objeto Gasto.
     *
     * @param rs ResultSet con los datos de la fila actual
     * @return objeto Gasto construido
     * @throws SQLException si ocurre un error al leer el ResultSet
     */
    private Gasto mapearGasto(ResultSet rs) throws SQLException {
        Gasto gasto = new Gasto(
            rs.getInt("id_gasto"),
            rs.getInt("id_usuario"),
            rs.getInt("id_categoria"),
            rs.getString("descripcion"),
            rs.getBigDecimal("monto"),
            rs.getDate("fecha_gasto").toLocalDate()
        );
        gasto.setNombreCategoria(rs.getString("nombre_categoria"));
        return gasto;
    }
}
