package com.eoapp.menu;

import com.eoapp.dao.CategoriaDAO;
import com.eoapp.dao.GastoDAO;
import com.eoapp.dao.UsuarioDAO;
import com.eoapp.modelo.Categoria;
import com.eoapp.modelo.Gasto;
import com.eoapp.modelo.Usuario;
import com.eoapp.util.ConsolaUtil;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 * Clase MenuPrincipal
 * Gestiona la navegación e interacción con el usuario en consola.
 *
 * @author [Tu Nombre]
 * @version 1.0
 */
public class MenuPrincipal {

    private final Scanner      escaner;
    private final GastoDAO     gastoDao;
    private final CategoriaDAO categoriaDao;
    private final UsuarioDAO   usuarioDao;
    private Usuario            usuarioActivo;

    public MenuPrincipal() {
        this.escaner      = new Scanner(System.in);
        this.gastoDao     = new GastoDAO();
        this.categoriaDao = new CategoriaDAO();
        this.usuarioDao   = new UsuarioDAO();
    }

    // ═══════════════════════════════════════════════
    //  INICIO
    // ═══════════════════════════════════════════════

    /**
     * Punto de entrada del menú: muestra la pantalla de bienvenida.
     */
    public void iniciar() {
        mostrarBienvenida();
        menuAutenticacion();
    }

    private void mostrarBienvenida() {
        System.out.println("╔═══════════════════════════════════════════════╗");
        System.out.println("║          EOAPP - GASTOS PERSONALES            ║");
        System.out.println("║         Gestiona tus finanzas al día          ║");
        System.out.println("╚═══════════════════════════════════════════════╝");
    }

    // ═══════════════════════════════════════════════
    //  AUTENTICACIÓN
    // ═══════════════════════════════════════════════

    private void menuAutenticacion() {
        boolean activo = true;
        while (activo) {
            ConsolaUtil.mostrarEncabezado("Inicio de Sesión");
            System.out.println("  1. Iniciar sesión");
            System.out.println("  2. Registrar nuevo usuario");
            System.out.println("  0. Salir");
            ConsolaUtil.mostrarSeparador();
            int opcion = leerEntero("Seleccione una opción");
            switch (opcion) {
                case 1 -> activo = !iniciarSesion();
                case 2 -> registrarUsuario();
                case 0 -> { System.out.println("\n  ¡Hasta pronto! 👋\n"); activo = false; }
                default -> ConsolaUtil.mostrarError("Opción inválida.");
            }
        }
    }

    private boolean iniciarSesion() {
        System.out.print("  Correo     : ");
        String correo = escaner.nextLine().trim();
        System.out.print("  Contraseña : ");
        String contrasena = escaner.nextLine().trim();

        usuarioActivo = usuarioDao.autenticarUsuario(correo, contrasena);
        if (usuarioActivo != null) {
            ConsolaUtil.mostrarExito("Bienvenido/a, " + usuarioActivo.getNombre() + "!");
            menuGastos();
            return true;
        } else {
            ConsolaUtil.mostrarError("Correo o contraseña incorrectos.");
            return false;
        }
    }

    private void registrarUsuario() {
        ConsolaUtil.mostrarEncabezado("Registrar Usuario");
        System.out.print("  Nombre     : ");
        String nombre = escaner.nextLine().trim();
        System.out.print("  Apellido   : ");
        String apellido = escaner.nextLine().trim();
        System.out.print("  Correo     : ");
        String correo = escaner.nextLine().trim();
        System.out.print("  Contraseña : ");
        String contrasena = escaner.nextLine().trim();

        Usuario nuevoUsuario = new Usuario(nombre, apellido, correo, contrasena);
        if (usuarioDao.insertarUsuario(nuevoUsuario)) {
            ConsolaUtil.mostrarExito("Usuario registrado exitosamente.");
        } else {
            ConsolaUtil.mostrarError("No se pudo registrar el usuario. El correo puede estar en uso.");
        }
    }

    // ═══════════════════════════════════════════════
    //  MENÚ PRINCIPAL DE GASTOS
    // ═══════════════════════════════════════════════

    private void menuGastos() {
        boolean activo = true;
        while (activo) {
            ConsolaUtil.mostrarEncabezado("Menú Principal - " + usuarioActivo.getNombre());
            System.out.println("  1. Registrar nuevo gasto");
            System.out.println("  2. Ver mis gastos");
            System.out.println("  3. Actualizar un gasto");
            System.out.println("  4. Eliminar un gasto");
            System.out.println("  5. Ver total de gastos del mes");
            System.out.println("  6. Gestionar categorías");
            System.out.println("  0. Cerrar sesión");
            ConsolaUtil.mostrarSeparador();
            int opcion = leerEntero("Seleccione una opción");
            switch (opcion) {
                case 1 -> registrarGasto();
                case 2 -> verMisGastos();
                case 3 -> actualizarGasto();
                case 4 -> eliminarGasto();
                case 5 -> verTotalMensual();
                case 6 -> menuCategorias();
                case 0 -> { ConsolaUtil.mostrarInfo("Sesión cerrada."); activo = false; }
                default -> ConsolaUtil.mostrarError("Opción inválida.");
            }
        }
    }

    // ─────────── CRUD Gastos ───────────

    private void registrarGasto() {
        ConsolaUtil.mostrarEncabezado("Registrar Gasto");

        List<Categoria> categorias = categoriaDao.consultarTodasLasCategorias();
        ConsolaUtil.mostrarTablasCategorias(categorias);
        if (categorias.isEmpty()) return;

        int idCategoria = leerEntero("ID de categoría");
        System.out.print("  Descripción : ");
        String descripcion = escaner.nextLine().trim();
        double montoDouble = leerDecimal("Monto");
        BigDecimal monto   = BigDecimal.valueOf(montoDouble);
        LocalDate fecha    = leerFecha("Fecha del gasto (YYYY-MM-DD)");

        Gasto gasto = new Gasto(usuarioActivo.getIdUsuario(), idCategoria, descripcion, monto, fecha);
        if (gastoDao.insertarGasto(gasto)) {
            ConsolaUtil.mostrarExito("Gasto registrado correctamente.");
        } else {
            ConsolaUtil.mostrarError("No se pudo registrar el gasto.");
        }
    }

    private void verMisGastos() {
        ConsolaUtil.mostrarEncabezado("Mis Gastos");
        List<Gasto> gastos = gastoDao.consultarGastosPorUsuario(usuarioActivo.getIdUsuario());
        ConsolaUtil.mostrarTablaGastos(gastos);
    }

    private void actualizarGasto() {
        ConsolaUtil.mostrarEncabezado("Actualizar Gasto");
        verMisGastos();

        int idGasto = leerEntero("ID del gasto a actualizar");
        Gasto gasto = gastoDao.consultarGastoPorId(idGasto);

        if (gasto == null || gasto.getIdUsuario() != usuarioActivo.getIdUsuario()) {
            ConsolaUtil.mostrarError("Gasto no encontrado o no pertenece a tu cuenta.");
            return;
        }

        List<Categoria> categorias = categoriaDao.consultarTodasLasCategorias();
        ConsolaUtil.mostrarTablasCategorias(categorias);

        System.out.print("  Nueva categoría (ID) [actual: " + gasto.getIdCategoria() + "]: ");
        String inputCategoria = escaner.nextLine().trim();
        if (!inputCategoria.isEmpty()) gasto.setIdCategoria(Integer.parseInt(inputCategoria));

        System.out.print("  Nueva descripción [actual: " + gasto.getDescripcion() + "]: ");
        String inputDesc = escaner.nextLine().trim();
        if (!inputDesc.isEmpty()) gasto.setDescripcion(inputDesc);

        System.out.print("  Nuevo monto [actual: " + gasto.getMonto() + "]: ");
        String inputMonto = escaner.nextLine().trim();
        if (!inputMonto.isEmpty()) gasto.setMonto(new BigDecimal(inputMonto));

        System.out.print("  Nueva fecha (YYYY-MM-DD) [actual: " + gasto.getFechaGasto() + "]: ");
        String inputFecha = escaner.nextLine().trim();
        if (!inputFecha.isEmpty()) {
            try { gasto.setFechaGasto(LocalDate.parse(inputFecha)); }
            catch (DateTimeParseException e) { ConsolaUtil.mostrarError("Formato de fecha inválido."); return; }
        }

        if (gastoDao.actualizarGasto(gasto)) {
            ConsolaUtil.mostrarExito("Gasto actualizado correctamente.");
        } else {
            ConsolaUtil.mostrarError("No se pudo actualizar el gasto.");
        }
    }

    private void eliminarGasto() {
        ConsolaUtil.mostrarEncabezado("Eliminar Gasto");
        verMisGastos();

        int idGasto = leerEntero("ID del gasto a eliminar");
        Gasto gasto = gastoDao.consultarGastoPorId(idGasto);

        if (gasto == null || gasto.getIdUsuario() != usuarioActivo.getIdUsuario()) {
            ConsolaUtil.mostrarError("Gasto no encontrado o no pertenece a tu cuenta.");
            return;
        }

        System.out.print("  ¿Confirmar eliminación? (s/n): ");
        String confirmacion = escaner.nextLine().trim().toLowerCase();
        if (confirmacion.equals("s")) {
            if (gastoDao.eliminarGasto(idGasto)) {
                ConsolaUtil.mostrarExito("Gasto eliminado correctamente.");
            } else {
                ConsolaUtil.mostrarError("No se pudo eliminar el gasto.");
            }
        } else {
            ConsolaUtil.mostrarInfo("Operación cancelada.");
        }
    }

    private void verTotalMensual() {
        ConsolaUtil.mostrarEncabezado("Total Mensual");
        BigDecimal total = gastoDao.calcularTotalGastosMensuales(usuarioActivo.getIdUsuario());
        ConsolaUtil.mostrarTotalMensual(total);
    }

    // ═══════════════════════════════════════════════
    //  MENÚ CATEGORÍAS
    // ═══════════════════════════════════════════════

    private void menuCategorias() {
        boolean activo = true;
        while (activo) {
            ConsolaUtil.mostrarEncabezado("Gestión de Categorías");
            System.out.println("  1. Ver todas las categorías");
            System.out.println("  2. Crear categoría");
            System.out.println("  3. Actualizar categoría");
            System.out.println("  4. Eliminar categoría");
            System.out.println("  0. Volver");
            ConsolaUtil.mostrarSeparador();
            int opcion = leerEntero("Seleccione una opción");
            switch (opcion) {
                case 1 -> { ConsolaUtil.mostrarEncabezado("Categorías"); ConsolaUtil.mostrarTablasCategorias(categoriaDao.consultarTodasLasCategorias()); }
                case 2 -> crearCategoria();
                case 3 -> actualizarCategoria();
                case 4 -> eliminarCategoria();
                case 0 -> activo = false;
                default -> ConsolaUtil.mostrarError("Opción inválida.");
            }
        }
    }

    private void crearCategoria() {
        ConsolaUtil.mostrarEncabezado("Nueva Categoría");
        System.out.print("  Nombre      : ");
        String nombre = escaner.nextLine().trim();
        System.out.print("  Descripción : ");
        String descripcion = escaner.nextLine().trim();

        Categoria categoria = new Categoria(nombre, descripcion);
        if (categoriaDao.insertarCategoria(categoria)) {
            ConsolaUtil.mostrarExito("Categoría creada exitosamente.");
        } else {
            ConsolaUtil.mostrarError("No se pudo crear la categoría.");
        }
    }

    private void actualizarCategoria() {
        ConsolaUtil.mostrarEncabezado("Actualizar Categoría");
        ConsolaUtil.mostrarTablasCategorias(categoriaDao.consultarTodasLasCategorias());

        int idCategoria = leerEntero("ID de la categoría a actualizar");
        Categoria categoria = categoriaDao.consultarCategoriaPorId(idCategoria);
        if (categoria == null) { ConsolaUtil.mostrarError("Categoría no encontrada."); return; }

        System.out.print("  Nuevo nombre [actual: " + categoria.getNombre() + "]: ");
        String nombre = escaner.nextLine().trim();
        if (!nombre.isEmpty()) categoria.setNombre(nombre);

        System.out.print("  Nueva descripción [actual: " + categoria.getDescripcion() + "]: ");
        String desc = escaner.nextLine().trim();
        if (!desc.isEmpty()) categoria.setDescripcion(desc);

        if (categoriaDao.actualizarCategoria(categoria)) {
            ConsolaUtil.mostrarExito("Categoría actualizada correctamente.");
        } else {
            ConsolaUtil.mostrarError("No se pudo actualizar la categoría.");
        }
    }

    private void eliminarCategoria() {
        ConsolaUtil.mostrarEncabezado("Eliminar Categoría");
        ConsolaUtil.mostrarTablasCategorias(categoriaDao.consultarTodasLasCategorias());

        int idCategoria = leerEntero("ID de la categoría a eliminar");
        System.out.print("  ¿Confirmar eliminación? (s/n): ");
        String confirmacion = escaner.nextLine().trim().toLowerCase();

        if (confirmacion.equals("s")) {
            if (categoriaDao.eliminarCategoria(idCategoria)) {
                ConsolaUtil.mostrarExito("Categoría eliminada correctamente.");
            } else {
                ConsolaUtil.mostrarError("No se pudo eliminar. Puede tener gastos asociados.");
            }
        } else {
            ConsolaUtil.mostrarInfo("Operación cancelada.");
        }
    }

    // ═══════════════════════════════════════════════
    //  UTILIDADES DE LECTURA
    // ═══════════════════════════════════════════════

    private int leerEntero(String etiqueta) {
        System.out.print("  " + etiqueta + ": ");
        try {
            int valor = Integer.parseInt(escaner.nextLine().trim());
            return valor;
        } catch (NumberFormatException e) {
            ConsolaUtil.mostrarError("Ingrese un número válido.");
            return leerEntero(etiqueta);
        }
    }

    private double leerDecimal(String etiqueta) {
        System.out.print("  " + etiqueta + ": ");
        try {
            return Double.parseDouble(escaner.nextLine().trim());
        } catch (NumberFormatException e) {
            ConsolaUtil.mostrarError("Ingrese un valor numérico válido.");
            return leerDecimal(etiqueta);
        }
    }

    private LocalDate leerFecha(String etiqueta) {
        System.out.print("  " + etiqueta + ": ");
        try {
            return LocalDate.parse(escaner.nextLine().trim());
        } catch (DateTimeParseException e) {
            ConsolaUtil.mostrarError("Formato inválido. Use YYYY-MM-DD (ej: 2026-04-08).");
            return leerFecha(etiqueta);
        }
    }
}
