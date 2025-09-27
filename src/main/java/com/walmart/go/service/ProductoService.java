package com.walmart.go.service;

import com.walmart.go.config.DataInitializer;
import com.walmart.go.exception.ResourceNotFoundException;
import com.walmart.go.model.Producto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Servicio que gestiona la lógica de negocio relacionada con productos.
 * Proporciona métodos para consultar, buscar y validar productos.
 */
@Service
public class ProductoService {
    
    private static final Logger logger = LoggerFactory.getLogger(ProductoService.class);
    
    @Autowired
    private DataInitializer dataInitializer;
    
    
    public List<Producto> obtenerProductosPorTienda(Long tiendaId) {
        logger.debug("Obteniendo productos para tienda ID: {}", tiendaId);
        
        
        if (tiendaId == null || tiendaId != 1L) {
            logger.warn("Intento de acceso a tienda inexistente: {}", tiendaId);
            throw new ResourceNotFoundException("La tienda con ID " + tiendaId + " no existe");
        }
        
        List<Producto> productos = dataInitializer.getProductos();
        logger.debug("Se encontraron {} productos en la tienda {}", productos.size(), tiendaId);
        
        return productos;
    }
    
    
    public void validarExistenciaProductos(List<Long> productosIds) {
        logger.debug("Validando existencia de {} productos", productosIds.size());
        
        if (productosIds == null || productosIds.isEmpty()) {
            logger.debug("Lista de productos vacía, validación exitosa");
            return;
        }
        
        List<Producto> productos = dataInitializer.getProductos();
        List<Long> idsExistentes = productos.stream()
                .map(Producto::getId)
                .collect(Collectors.toList());
        
        for (Long productoId : productosIds) {
            if (!idsExistentes.contains(productoId)) {
                logger.warn("Producto con ID {} no encontrado", productoId);
                throw new ResourceNotFoundException("El producto con ID " + productoId + " no existe");
            }
        }
        
        logger.debug("Validación exitosa: todos los productos existen");
    }
    
    
    public Producto obtenerProductoPorId(Long productoId) {
        logger.debug("Buscando producto con ID: {}", productoId);
        
        if (productoId == null) {
            throw new IllegalArgumentException("El ID del producto no puede ser nulo");
        }
        
        Optional<Producto> producto = dataInitializer.getProductos().stream()
                .filter(p -> p.getId().equals(productoId))
                .findFirst();
        
        if (producto.isPresent()) {
            logger.debug("Producto encontrado: {}", producto.get().getNombre());
            return producto.get();
        } else {
            logger.warn("Producto con ID {} no encontrado", productoId);
            throw new ResourceNotFoundException("El producto con ID " + productoId + " no existe");
        }
    }
    
    
    public Producto buscarPorCodigoBarras(String codigoBarras) {
        logger.debug("Buscando producto con código de barras: {}", codigoBarras);
        
        if (codigoBarras == null || codigoBarras.trim().isEmpty()) {
            throw new IllegalArgumentException("El código de barras no puede estar vacío");
        }
        
        String codigoLimpio = codigoBarras.trim();
        
        Optional<Producto> producto = dataInitializer.getProductos().stream()
                .filter(p -> p.getBarcode() != null && p.getBarcode().equals(codigoLimpio))
                .findFirst();
        
        if (producto.isPresent()) {
            logger.debug("Producto encontrado por código de barras: {}", producto.get().getNombre());
            return producto.get();
        } else {
            logger.warn("No se encontró producto con código de barras: {}", codigoBarras);
            throw new ResourceNotFoundException("No se encontró producto con el código de barras " + codigoBarras);
        }
    }
    
    
    public List<Producto> buscarProductosPorTexto(Long tiendaId, String termino) {
        logger.debug("Buscando productos en tienda {} con término: '{}'", tiendaId, termino);
        
        
        if (tiendaId == null || tiendaId != 1L) {
            logger.warn("Intento de búsqueda en tienda inexistente: {}", tiendaId);
            throw new ResourceNotFoundException("La tienda con ID " + tiendaId + " no existe");
        }
        
        List<Producto> todosLosProductos = dataInitializer.getProductos();
        
        
        if (termino == null || termino.trim().isEmpty()) {
            logger.debug("Término de búsqueda vacío, devolviendo todos los productos");
            return todosLosProductos;
        }
        
        String terminoLimpio = termino.trim().toLowerCase();
        
        List<Producto> productosEncontrados = todosLosProductos.stream()
                .filter(p -> p.getNombre() != null && 
                           p.getNombre().toLowerCase().contains(terminoLimpio))
                .collect(Collectors.toList());
        
        logger.debug("Se encontraron {} productos que coinciden con '{}'", 
                    productosEncontrados.size(), termino);
        
        return productosEncontrados;
    }
}