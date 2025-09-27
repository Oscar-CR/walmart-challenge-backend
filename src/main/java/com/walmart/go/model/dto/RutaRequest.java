package com.walmart.go.model.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;

/**
 * DTO para solicitudes de cálculo de ruta
 */
public class RutaRequest {
    
    @NotNull(message = "La lista de productos no puede ser nula")
    @Size(max = 20, message = "No se pueden procesar más de 20 productos por ruta")
    private List<Long> productos;
    
    public RutaRequest() {
    }
    
    public RutaRequest(List<Long> productos) {
        this.productos = productos;
    }
    
    public List<Long> getProductos() {
        return productos;
    }
    
    public void setProductos(List<Long> productos) {
        this.productos = productos;
    }
}