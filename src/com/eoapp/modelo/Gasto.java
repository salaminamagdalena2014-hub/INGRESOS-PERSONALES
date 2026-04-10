package com.eoapp.modelo;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Clase Gasto
 * Representa un registro de gasto personal en el sistema EoApp.
 *
 * @author [Tu Nombre]
 * @version 1.0
 */
public class Gasto {

    private int        idGasto;
    private int        idUsuario;
    private int        idCategoria;
    private String     descripcion;
    private BigDecimal monto;
    private LocalDate  fechaGasto;
    private String     nombreCategoria; // Campo auxiliar para consultas con JOIN

    // ──────────── Constructores ────────────

    public Gasto() {}

    public Gasto(int idGasto, int idUsuario, int idCategoria,
                 String descripcion, BigDecimal monto, LocalDate fechaGasto) {
        this.idGasto     = idGasto;
        this.idUsuario   = idUsuario;
        this.idCategoria = idCategoria;
        this.descripcion = descripcion;
        this.monto       = monto;
        this.fechaGasto  = fechaGasto;
    }

    public Gasto(int idUsuario, int idCategoria,
                 String descripcion, BigDecimal monto, LocalDate fechaGasto) {
        this.idUsuario   = idUsuario;
        this.idCategoria = idCategoria;
        this.descripcion = descripcion;
        this.monto       = monto;
        this.fechaGasto  = fechaGasto;
    }

    // ──────────── Getters y Setters ────────────

    public int getIdGasto() {
        return idGasto;
    }

    public void setIdGasto(int idGasto) {
        this.idGasto = idGasto;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public LocalDate getFechaGasto() {
        return fechaGasto;
    }

    public void setFechaGasto(LocalDate fechaGasto) {
        this.fechaGasto = fechaGasto;
    }

    public String getNombreCategoria() {
        return nombreCategoria;
    }

    public void setNombreCategoria(String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
    }

    // ──────────── toString ────────────

    @Override
    public String toString() {
        return String.format(
            "Gasto{id=%d, categoria='%s', descripcion='%s', monto=$%.2f, fecha=%s}",
            idGasto,
            nombreCategoria != null ? nombreCategoria : String.valueOf(idCategoria),
            descripcion,
            monto,
            fechaGasto
        );
    }
}
