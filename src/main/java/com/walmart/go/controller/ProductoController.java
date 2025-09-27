package com.walmart.go.controller;

import com.walmart.go.model.Producto;
import com.walmart.go.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Maneja funcionalidades como escáner de códigos de barras.
 */
@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

   
    @GetMapping
    public ResponseEntity<Producto> buscarPorCodigoBarras(@RequestParam String barcode) {

       
        if (barcode == null || barcode.trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        try {
            Producto producto = productoService.buscarPorCodigoBarras(barcode.trim());
            return ResponseEntity.ok(producto);
        } catch (Exception e) {
           
            throw e;
        }
    }
}