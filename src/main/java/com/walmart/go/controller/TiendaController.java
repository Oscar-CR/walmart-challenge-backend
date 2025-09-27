package com.walmart.go.controller;

import com.walmart.go.model.Producto;
import com.walmart.go.model.dto.RutaRequest;
import com.walmart.go.model.dto.RutaResponse;
import com.walmart.go.service.ProductoService;
import com.walmart.go.service.RutaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 
 * Maneja endpoints relacionados con productos y rutas de una tienda específica.
 */
@RestController
@RequestMapping("/api/tienda")
public class TiendaController {

    @Autowired
    private ProductoService productoService;

    @Autowired
    private RutaService rutaService;

    
    @GetMapping("/{tiendaId}/productos")
    public ResponseEntity<List<Producto>> obtenerProductos(@PathVariable Long tiendaId) {

        
        if (tiendaId == null) {
            return ResponseEntity.badRequest().build();
        }

        try {
            List<Producto> productos = productoService.obtenerProductosPorTienda(tiendaId);
            return ResponseEntity.ok(productos);
        } catch (Exception e) {
            
            throw e;
        }
    }


    @GetMapping("/{tiendaId}/productos/search")
    public ResponseEntity<List<Producto>> buscarProductos(@PathVariable Long tiendaId,
                                                         @RequestParam(required = false) String q) {

        
        if (tiendaId == null) {
            return ResponseEntity.badRequest().build();
        }

        try {
            List<Producto> productos = productoService.buscarProductosPorTexto(tiendaId, q);
            return ResponseEntity.ok(productos);
        } catch (Exception e) {
            
            throw e;
        }
    }


    
    @PostMapping("/{tiendaId}/ruta")
    public ResponseEntity<RutaResponse> calcularRuta(@PathVariable Long tiendaId,
                                                    @Valid @RequestBody RutaRequest request) {

        
        if (tiendaId == null) {
            return ResponseEntity.badRequest().build();
        }

        
        if (!tiendaId.equals(1L)) {
            return ResponseEntity.notFound().build();
        }

        try {
            
            productoService.validarExistenciaProductos(request.getProductos());

            
            RutaResponse rutaResponse = rutaService.calcularRutaOptimizada(request.getProductos());

            return ResponseEntity.ok(rutaResponse);
        } catch (IllegalArgumentException e) {
            
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            
            throw e;
        }
    }
}