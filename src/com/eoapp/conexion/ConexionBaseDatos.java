package com.eoapp.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase ConexionBaseDatos
 * Gestiona la conexión a la base de datos MySQL mediante JDBC.
 * Implementa el patrón Singleton para reutilizar la conexión.
 *
 * @author [Tu Nombre]
 * @version 1.0
 */
public class ConexionBaseDatos {

    // Parámetros de conexión
    private static final String URL_JDBC     = "jdbc:mysql://localhost:3306/eoapp_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USUARIO_BD   = "root";
    private static final String CONTRASENA_BD = "root";
    private static final String DRIVER_JDBC  = "com.mysql.cj.jdbc.Driver";

    // Instancia única (Singleton)
    private static ConexionBaseDatos instancia;
    private Connection conexion;

    /**
     * Constructor privado: carga el driver JDBC.
     */
    private ConexionBaseDatos() {
        try {
            Class.forName(DRIVER_JDBC);
        } catch (ClassNotFoundException e) {
            System.err.println("[ERROR] Driver MySQL no encontrado: " + e.getMessage());
        }
    }

    /**
     * Retorna la instancia única de la clase.
     *
     * @return instancia de ConexionBaseDatos
     */
    public static ConexionBaseDatos obtenerInstancia() {
        if (instancia == null) {
            instancia = new ConexionBaseDatos();
        }
        return instancia;
    }

    /**
     * Abre y retorna la conexión activa a la base de datos.
     *
     * @return objeto Connection activo
     */
    public Connection obtenerConexion() {
        try {
            if (conexion == null || conexion.isClosed()) {
                conexion = DriverManager.getConnection(URL_JDBC, USUARIO_BD, CONTRASENA_BD);
                System.out.println("[INFO] Conexión a la base de datos establecida.");
            }
        } catch (SQLException e) {
            System.err.println("[ERROR] No se pudo conectar a la base de datos: " + e.getMessage());
        }
        return conexion;
    }

    /**
     * Cierra la conexión activa con la base de datos.
     */
    public void cerrarConexion() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
                System.out.println("[INFO] Conexión cerrada correctamente.");
            }
        } catch (SQLException e) {
            System.err.println("[ERROR] Error al cerrar la conexión: " + e.getMessage());
        }
    }
}
