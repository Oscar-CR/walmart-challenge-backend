package com.walmart.go.model.dto;

import com.walmart.go.model.Nodo;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.util.List;

/**
 * DTO para respuestas de cálculo de ruta optimizada
 */
public class RutaResponse {
    
    @NotNull(message = "La ruta no puede ser nula")
    private List<Nodo> ruta;
    
    @PositiveOrZero(message = "La distancia total debe ser positiva o cero")
    private double distanciaTotal;
    
    @NotNull(message = "El tiempo estimado no puede ser nulo")
    private String tiempoEstimado;
    
    public RutaResponse() {
    }
    
    public RutaResponse(List<Nodo> ruta, double distanciaTotal, String tiempoEstimado) {
        this.ruta = ruta;
        this.distanciaTotal = distanciaTotal;
        this.tiempoEstimado = tiempoEstimado;
    }
    
    public List<Nodo> getRuta() {
        return ruta;
    }
    
    public void setRuta(List<Nodo> ruta) {
        this.ruta = ruta;
    }
    
    public double getDistanciaTotal() {
        return distanciaTotal;
    }
    
    public void setDistanciaTotal(double distanciaTotal) {
        this.distanciaTotal = distanciaTotal;
    }
    
    public String getTiempoEstimado() {
        return tiempoEstimado;
    }
    
    public void setTiempoEstimado(String tiempoEstimado) {
        this.tiempoEstimado = tiempoEstimado;
    }
}