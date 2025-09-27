package com.walmart.go.model;

/**
 * Representa una sucursal de Walmart con información de ubicación y afluencia.
 */
public class Sucursal {
    private Long id;
    private String nombre;
    private String direccion;
    private String afluencia; 
    private String urlImagen;

    public Sucursal() {}

    public Sucursal(Long id, String nombre, String direccion, String afluencia, String urlImagen) {
        this.id = id;
        this.nombre = nombre;
        this.direccion = direccion;
        this.afluencia = afluencia;
        this.urlImagen = urlImagen;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getAfluencia() {
        return afluencia;
    }

    public void setAfluencia(String afluencia) {
        this.afluencia = afluencia;
    }

    public String getUrlImagen() {
        return urlImagen;
    }

    public void setUrlImagen(String urlImagen) {
        this.urlImagen = urlImagen;
    }

    @Override
    public String toString() {
        return "Sucursal{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", direccion='" + direccion + '\'' +
                ", afluencia='" + afluencia + '\'' +
                '}';
    }
}