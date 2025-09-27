package com.walmart.go.model;

/**
 * Representa un producto disponible en la tienda.
 */
public class Producto {
    private Long id;
    private String nombre;
    private String descripcion;
    private String pasillo;
    private String barcode;
    private Double precio;
    private Double precioAnterior;
    private String urlImagen;
    private Integer stock;
    private Long nodoId;

    public Producto() {}

    public Producto(Long id, String nombre, String descripcion, String pasillo, 
                   String barcode, Double precio, String urlImagen, Integer stock, Long nodoId) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.pasillo = pasillo;
        this.barcode = barcode;
        this.precio = precio;
        this.urlImagen = urlImagen;
        this.stock = stock;
        this.nodoId = nodoId;
    }

    public Producto(Long id, String nombre, String descripcion, String pasillo, 
                   String barcode, Double precio, Double precioAnterior, String urlImagen, Integer stock, Long nodoId) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.pasillo = pasillo;
        this.barcode = barcode;
        this.precio = precio;
        this.precioAnterior = precioAnterior;
        this.urlImagen = urlImagen;
        this.stock = stock;
        this.nodoId = nodoId;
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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getPasillo() {
        return pasillo;
    }

    public void setPasillo(String pasillo) {
        this.pasillo = pasillo;
    }

    public String getBarcode() {
        return barcode;
    }

    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Double getPrecioAnterior() {
        return precioAnterior;
    }

    public void setPrecioAnterior(Double precioAnterior) {
        this.precioAnterior = precioAnterior;
    }

    public String getUrlImagen() {
        return urlImagen;
    }

    public void setUrlImagen(String urlImagen) {
        this.urlImagen = urlImagen;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Long getNodoId() {
        return nodoId;
    }

    public void setNodoId(Long nodoId) {
        this.nodoId = nodoId;
    }

    @Override
    public String toString() {
        return "Producto{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", pasillo='" + pasillo + '\'' +
                ", barcode='" + barcode + '\'' +
                ", precio=" + precio +
                ", nodoId=" + nodoId +
                '}';
    }
}