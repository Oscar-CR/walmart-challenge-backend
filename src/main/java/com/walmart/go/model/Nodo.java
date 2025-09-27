package com.walmart.go.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa un nodo en el grafo de la tienda con coordenadas y conexiones.
 */
public class Nodo {
    private Long id;
    private double x;
    private double y;
    private TipoNodo tipo;
    private List<Conexion> conexiones;

    public Nodo() {
        this.conexiones = new ArrayList<>();
    }

    public Nodo(Long id, double x, double y, TipoNodo tipo) {
        this.id = id;
        this.x = x;
        this.y = y;
        this.tipo = tipo;
        this.conexiones = new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public TipoNodo getTipo() {
        return tipo;
    }

    public void setTipo(TipoNodo tipo) {
        this.tipo = tipo;
    }

    public List<Conexion> getConexiones() {
        return conexiones;
    }

    public void setConexiones(List<Conexion> conexiones) {
        this.conexiones = conexiones;
    }

    
    public void agregarConexion(Long nodoDestinoId, double distancia) {
        this.conexiones.add(new Conexion(nodoDestinoId, distancia));
    }

    @Override
    public String toString() {
        return "Nodo{" +
                "id=" + id +
                ", x=" + x +
                ", y=" + y +
                ", tipo=" + tipo +
                ", conexiones=" + conexiones.size() +
                '}';
    }
}