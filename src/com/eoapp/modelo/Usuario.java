package com.eoapp.modelo;

/**
 * Clase Usuario
 * Representa un usuario registrado en el sistema EoApp.
 *
 * @author [Tu Nombre]
 * @version 1.0
 */
public class Usuario {

    private int    idUsuario;
    private String nombre;
    private String apellido;
    private String correo;
    private String contrasena;

    // ──────────── Constructores ────────────

    public Usuario() {}

    public Usuario(int idUsuario, String nombre, String apellido,
                   String correo, String contrasena) {
        this.idUsuario  = idUsuario;
        this.nombre     = nombre;
        this.apellido   = apellido;
        this.correo     = correo;
        this.contrasena = contrasena;
    }

    public Usuario(String nombre, String apellido, String correo, String contrasena) {
        this.nombre     = nombre;
        this.apellido   = apellido;
        this.correo     = correo;
        this.contrasena = contrasena;
    }

    // ──────────── Getters y Setters ────────────

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    // ──────────── toString ────────────

    @Override
    public String toString() {
        return String.format("Usuario{id=%d, nombre='%s %s', correo='%s'}",
                idUsuario, nombre, apellido, correo);
    }
}
