package com.eoapp.util;

import com.eoapp.modelo.Categoria;
import com.eoapp.modelo.Gasto;
import com.eoapp.modelo.Usuario;

import java.math.BigDecimal;
import java.util.List;

/**
 * Clase ConsolaUtil
 * Utilidades para mostrar información formateada en consola.
 *
 * @author [Tu Nombre]
 * @version 1.0
 */
public class ConsolaUtil {

    private static final String LINEA_SIMPLE  = "─".repeat(65);
    private static final String LINEA_DOBLE   = "═".repeat(65);

    // ─────────── Encabezados ───────────

    public static void mostrarEncabezado(String titulo) {
        System.out.println();
        System.out.println(LINEA_DOBLE);
        System.out.printf("  %s%n", titulo.toUpperCase());
        System.out.println(LINEA_DOBLE);
    }

    public static void mostrarSeparador() {
        System.out.println(LINEA_SIMPLE);
    }

    // ─────────── Mensajes de estado ───────────

    public static void mostrarExito(String mensaje) {
        System.out.println("  ✔ " + mensaje);
    }

    public static void mostrarError(String mensaje) {
        System.out.println("  ✘ ERROR: " + mensaje);
    }

    public static void mostrarInfo(String mensaje) {
        System.out.println("  ℹ " + mensaje);
    }

    // ─────────── Tablas de datos ───────────

    /**
     * Muestra la lista de categorías en formato tabla.
     */
    public static void mostrarTablasCategorias(List<Categoria> categorias) {
        if (categorias.isEmpty()) {
            mostrarInfo("No hay categorías registradas.");
            return;
        }
        System.out.printf("  %-5s %-20s %-35s%n", "ID", "NOMBRE", "DESCRIPCIÓN");
        mostrarSeparador();
        for (Categoria c : categorias) {
            System.out.printf("  %-5d %-20s %-35s%n",
                c.getIdCategoria(), c.getNombre(), c.getDescripcion());
        }
    }

    /**
     * Muestra la lista de usuarios en formato tabla.
     */
    public static void mostrarTablaUsuarios(List<Usuario> usuarios) {
        if (usuarios.isEmpty()) {
            mostrarInfo("No hay usuarios registrados.");
            return;
        }
        System.out.printf("  %-5s %-20s %-30s%n", "ID", "NOMBRE COMPLETO", "CORREO");
        mostrarSeparador();
        for (Usuario u : usuarios) {
            System.out.printf("  %-5d %-20s %-30s%n",
                u.getIdUsuario(), u.getNombre() + " " + u.getApellido(), u.getCorreo());
        }
    }

    /**
     * Muestra la lista de gastos en formato tabla.
     */
    public static void mostrarTablaGastos(List<Gasto> gastos) {
        if (gastos.isEmpty()) {
            mostrarInfo("No hay gastos registrados.");
            return;
        }
        System.out.printf("  %-5s %-15s %-25s %12s %-12s%n",
            "ID", "CATEGORÍA", "DESCRIPCIÓN", "MONTO ($)", "FECHA");
        mostrarSeparador();
        for (Gasto g : gastos) {
            System.out.printf("  %-5d %-15s %-25s %,12.2f %-12s%n",
                g.getIdGasto(),
                g.getNombreCategoria(),
                g.getDescripcion(),
                g.getMonto(),
                g.getFechaGasto()
            );
        }
    }

    /**
     * Muestra el total de gastos mensuales resaltado.
     */
    public static void mostrarTotalMensual(BigDecimal total) {
        mostrarSeparador();
        System.out.printf("  %-40s %,12.2f%n", "TOTAL GASTOS MES ACTUAL ($):", total);
        mostrarSeparador();
    }
}
