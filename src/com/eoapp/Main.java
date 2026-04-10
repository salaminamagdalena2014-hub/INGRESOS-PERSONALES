package com.eoapp;

import com.eoapp.conexion.ConexionBaseDatos;
import com.eoapp.menu.MenuPrincipal;

/**
 * Clase Main - Punto de entrada de EoApp
 * Aplicación de gestión de gastos personales con JDBC + MySQL.
 *
 * Estructura de paquetes:
 *   com.eoapp.conexion  → Gestión de conexión JDBC
 *   com.eoapp.modelo    → Clases de entidad (Gasto, Categoria, Usuario)
 *   com.eoapp.dao       → Capa de acceso a datos (CRUD)
 *   com.eoapp.menu      → Menús e interacción con el usuario
 *   com.eoapp.util      → Utilidades de consola y formato
 *
 * @author [Tu Nombre]
 * @version 1.0
 */
public class Main {

    public static void main(String[] args) {
        // Verificar conexión a la base de datos antes de iniciar
        ConexionBaseDatos conexion = ConexionBaseDatos.obtenerInstancia();
        if (conexion.obtenerConexion() == null) {
            System.err.println("[CRÍTICO] No se pudo establecer conexión con la base de datos.");
            System.err.println("          Verifique que MySQL esté corriendo y la BD 'eoapp_db' exista.");
            return;
        }

        // Lanzar menú principal
        MenuPrincipal menu = new MenuPrincipal();
        menu.iniciar();

        // Cerrar conexión al finalizar
        conexion.cerrarConexion();
    }
}
