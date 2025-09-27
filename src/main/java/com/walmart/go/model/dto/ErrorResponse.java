package com.walmart.go.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * DTO para respuestas de error consistentes en toda la API
 */
public class ErrorResponse {
    
    @NotBlank(message = "El código de error no puede estar vacío")
    private String error;
    
    @NotBlank(message = "El mensaje no puede estar vacío")
    private String mensaje;
    
    @NotNull(message = "El timestamp no puede ser nulo")
    private LocalDateTime timestamp;
    
    @NotBlank(message = "El path no puede estar vacío")
    private String path;
    
    public ErrorResponse() {
        this.timestamp = LocalDateTime.now();
    }
    
    public ErrorResponse(String error, String mensaje, String path) {
        this.error = error;
        this.mensaje = mensaje;
        this.path = path;
        this.timestamp = LocalDateTime.now();
    }
    
    public String getError() {
        return error;
    }
    
    public void setError(String error) {
        this.error = error;
    }
    
    public String getMensaje() {
        return mensaje;
    }
    
    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
    
    public String getPath() {
        return path;
    }
    
    public void setPath(String path) {
        this.path = path;
    }
}