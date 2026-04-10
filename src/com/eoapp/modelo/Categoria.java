package com.eoapp.modelo;

/**
 * Clase Categoria
 * Representa una categoría de gasto dentro del sistema EoApp.
 *
 * @author [Tu Nombre]
 * @version 1.0
 */
public class Categoria {

    private int    idCategoria;
    private String nombre;
    private String descripcion;

    // ──────────── Constructores ────────────

    public Categoria() {}

    public Categoria(int idCategoria, String nombre, String descripcion) {
        this.idCategoria = idCategoria;
        this.nombre      = nombre;
        this.descripcion = descripcion;
    }

    public Categoria(String nombre, String descripcion) {
        this.nombre      = nombre;
        this.descripcion = descripcion;
    }

    // ──────────── Getters y Setters ────────────

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    // ──────────── toString ────────────

    @Override
    public String toString() {
        return String.format("Categoria{id=%d, nombre='%s', descripcion='%s'}",
                idCategoria, nombre, descripcion);
    }
}
