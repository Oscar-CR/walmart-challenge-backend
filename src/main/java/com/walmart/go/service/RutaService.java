package com.walmart.go.service;

import com.walmart.go.config.DataInitializer;
import com.walmart.go.model.Grafo;
import com.walmart.go.model.Nodo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

/**
 * Servicio que implementa algoritmos de pathfinding para calcular rutas en el grafo de la tienda.
 */
@Service
public class RutaService {

    private static final Logger logger = LoggerFactory.getLogger(RutaService.class);

    @Autowired
    private DataInitializer dataInitializer;

    
    public List<Nodo> calcularRutaMasCorta(Long origenId, Long destinoId) {
        return dataInitializer.getGrafoTienda().calcularRutaMasCorta(origenId, destinoId);
    }

   
    public double calcularDistanciaEuclidiana(Long nodoId1, Long nodoId2) {
        return dataInitializer.getGrafoTienda().calcularDistanciaEuclidiana(nodoId1, nodoId2);
    }

    
    public com.walmart.go.model.dto.RutaResponse calcularRutaOptimizada(List<Long> productosIds) {
        logger.debug("Calculando ruta optimizada para {} productos", productosIds.size());

        if (productosIds == null || productosIds.isEmpty()) {
            logger.debug("Lista de productos vacía, retornando ruta vacía");
            return new com.walmart.go.model.dto.RutaResponse(new ArrayList<>(), 0.0, "0 minutos");
        }

       
        List<Long> nodosProductos = new ArrayList<>();
        for (Long productoId : productosIds) {
            try {
                com.walmart.go.model.Producto producto = dataInitializer.getProductos().stream()
                    .filter(p -> p.getId().equals(productoId))
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado: " + productoId));

                if (producto.getNodoId() != null) {
                    nodosProductos.add(producto.getNodoId());
                }
            } catch (Exception e) {
                logger.warn("Error obteniendo producto {}: {}", productoId, e.getMessage());
                throw new IllegalArgumentException("Producto inválido: " + productoId);
            }
        }

        
        List<Long> ordenOptimo = dataInitializer.getGrafoTienda().optimizarOrdenVisita(nodosProductos);

        
        List<com.walmart.go.model.Nodo> rutaCompleta = new ArrayList<>();
        double distanciaTotal = 0.0;

        for (int i = 0; i < ordenOptimo.size() - 1; i++) {
            Long nodoOrigen = ordenOptimo.get(i);
            Long nodoDestino = ordenOptimo.get(i + 1);

            List<com.walmart.go.model.Nodo> segmento = calcularRutaMasCorta(nodoOrigen, nodoDestino);
            if (segmento.isEmpty()) {
                logger.warn("No se pudo calcular ruta entre {} y {}", nodoOrigen, nodoDestino);
                throw new IllegalStateException("No existe ruta entre nodos " + nodoOrigen + " y " + nodoDestino);
            }

           
            if (!rutaCompleta.isEmpty()) {
                // Remover el último nodo ya que se duplica con el inicio del siguiente segmento
                rutaCompleta.remove(rutaCompleta.size() - 1);
            }
            rutaCompleta.addAll(segmento);

           
            for (int j = 0; j < segmento.size() - 1; j++) {
                distanciaTotal += calcularDistanciaEuclidiana(segmento.get(j).getId(), segmento.get(j + 1).getId());
            }
        }

       
        double velocidadMS = 1.2; 
        double tiempoSegundos = distanciaTotal / velocidadMS;
        double tiempoMinutos = tiempoSegundos / 60.0;
        String tiempoEstimado = String.format("%.0f minutos", Math.ceil(tiempoMinutos));

        logger.debug("Ruta optimizada calculada: {} nodos, distancia: {}m, tiempo: {}",
                    rutaCompleta.size(), distanciaTotal, tiempoEstimado);

        return new com.walmart.go.model.dto.RutaResponse(rutaCompleta, distanciaTotal, tiempoEstimado);
    }
}