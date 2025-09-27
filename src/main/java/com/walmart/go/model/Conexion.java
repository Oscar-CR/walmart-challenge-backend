package com.walmart.go.model;

/**
 * Representa una conexión entre dos nodos en el grafo de la tienda.
 */
public class Conexion {
    private Long nodoDestinoId;
    private double distancia;

    public Conexion() {}

    public Conexion(Long nodoDestinoId, double distancia) {
        this.nodoDestinoId = nodoDestinoId;
        this.distancia = distancia;
    }

    public Long getNodoDestinoId() {
        return nodoDestinoId;
    }

    public void setNodoDestinoId(Long nodoDestinoId) {
        this.nodoDestinoId = nodoDestinoId;
    }

    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    @Override
    public String toString() {
        return "Conexion{" +
                "nodoDestinoId=" + nodoDestinoId +
                ", distancia=" + distancia +
                '}';
    }
}