package com.walmart.go.model;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;

/**
 * Representa el grafo de la tienda con nodos y sus conexiones.
 
 */
public class Grafo {
    private static final Logger logger = LoggerFactory.getLogger(Grafo.class);

    private Map<Long, Nodo> nodos;
    private Nodo nodoEntrada;

    public Grafo() {
        this.nodos = new HashMap<>();
    }

    public Map<Long, Nodo> getNodos() {
        return nodos;
    }

    public void setNodos(Map<Long, Nodo> nodos) {
        this.nodos = nodos;
    }

    public Nodo getNodoEntrada() {
        return nodoEntrada;
    }

    public void setNodoEntrada(Nodo nodoEntrada) {
        this.nodoEntrada = nodoEntrada;
    }

    
    public void agregarNodo(Nodo nodo) {
        this.nodos.put(nodo.getId(), nodo);
        
        // Si es un nodo de entrada, lo establecemos como nodo de entrada
        if (nodo.getTipo() == TipoNodo.ENTRADA) {
            this.nodoEntrada = nodo;
        }
    }

    
    public Optional<Nodo> obtenerNodo(Long id) {
        return Optional.ofNullable(nodos.get(id));
    }

   
    public boolean existeNodo(Long id) {
        return nodos.containsKey(id);
    }

    
    public int getTamaño() {
        return nodos.size();
    }

    
    public double calcularDistanciaEuclidiana(Long nodoId1, Long nodoId2) {
        Optional<Nodo> nodo1 = obtenerNodo(nodoId1);
        Optional<Nodo> nodo2 = obtenerNodo(nodoId2);

        if (nodo1.isEmpty() || nodo2.isEmpty()) {
            throw new IllegalArgumentException("Uno o ambos nodos no existen");
        }

        Nodo n1 = nodo1.get();
        Nodo n2 = nodo2.get();

        double deltaX = n2.getX() - n1.getX();
        double deltaY = n2.getY() - n1.getY();

        return Math.sqrt(deltaX * deltaX + deltaY * deltaY);
    }

   
    public List<Long> optimizarOrdenVisita(List<Long> nodosDestino) {
        logger.debug("Optimizando orden de visita para {} nodos", nodosDestino.size());

        
        for (Long nodoId : nodosDestino) {
            if (!existeNodo(nodoId)) {
                logger.warn("Nodo destino {} no existe", nodoId);
                throw new IllegalArgumentException("El nodo " + nodoId + " no existe");
            }
        }

        if (nodosDestino.isEmpty()) {
            logger.debug("Lista de nodos destino vacía, retornando solo entrada");
            return List.of(1L);
        }

        
        Set<Long> porVisitar = new HashSet<>(nodosDestino);
        List<Long> rutaOptima = new ArrayList<>();

       
        Long nodoActual = 1L; // Nodo de entrada
        rutaOptima.add(nodoActual);

        while (!porVisitar.isEmpty()) {
            Long siguienteNodo = encontrarNodoMasCercano(nodoActual, porVisitar);
            if (siguienteNodo == null) {
                logger.warn("No se pudo encontrar siguiente nodo cercano desde {}", nodoActual);
                break;
            }

            rutaOptima.add(siguienteNodo);
            porVisitar.remove(siguienteNodo);
            nodoActual = siguienteNodo;
        }

        logger.debug("Ruta optimizada encontrada: {}", rutaOptima);
        return rutaOptima;
    }

    
    private Long encontrarNodoMasCercano(Long nodoActualId, Set<Long> candidatos) {
        if (candidatos.isEmpty()) {
            return null;
        }

        Long nodoMasCercano = null;
        double distanciaMinima = Double.MAX_VALUE;

        for (Long candidatoId : candidatos) {
            
            List<Nodo> ruta = calcularRutaMasCorta(nodoActualId, candidatoId);
            if (!ruta.isEmpty()) {
                
                double distanciaTotal = 0.0;
                for (int i = 0; i < ruta.size() - 1; i++) {
                    distanciaTotal += calcularDistanciaEuclidiana(ruta.get(i).getId(), ruta.get(i + 1).getId());
                }

                if (distanciaTotal < distanciaMinima) {
                    distanciaMinima = distanciaTotal;
                    nodoMasCercano = candidatoId;
                }
            }
        }

        return nodoMasCercano;
    }

    
    public List<Nodo> calcularRutaMasCorta(Long origenId, Long destinoId) {
        logger.debug("Calculando ruta más corta desde nodo {} hasta nodo {}", origenId, destinoId);

        
        if (!existeNodo(origenId) || !existeNodo(destinoId)) {
            logger.warn("Uno o ambos nodos no existen: origen={}, destino={}", origenId, destinoId);
            return new ArrayList<>();
        }

        if (origenId.equals(destinoId)) {
            logger.debug("Nodo origen y destino son iguales, retornando lista con un solo nodo");
            return List.of(obtenerNodo(origenId).get());
        }

        
        Map<Long, Long> padres = new HashMap<>();
        
        Queue<Long> cola = new LinkedList<>();
        
        Set<Long> visitados = new HashSet<>();

        
        cola.add(origenId);
        visitados.add(origenId);
        padres.put(origenId, null);

        boolean rutaEncontrada = false;

        while (!cola.isEmpty() && !rutaEncontrada) {
            Long nodoActualId = cola.poll();

            
            Nodo nodoActual = obtenerNodo(nodoActualId).get();
            for (var conexion : nodoActual.getConexiones()) {
                Long vecinoId = conexion.getNodoDestinoId();

                if (!visitados.contains(vecinoId)) {
                    visitados.add(vecinoId);
                    padres.put(vecinoId, nodoActualId);
                    cola.add(vecinoId);

                    
                    if (vecinoId.equals(destinoId)) {
                        rutaEncontrada = true;
                        break;
                    }
                }
            }
        }

        if (!rutaEncontrada) {
            logger.warn("No se encontró ruta entre los nodos {} y {}", origenId, destinoId);
            return new ArrayList<>();
        }

        
        List<Nodo> ruta = reconstruirRuta(padres, destinoId);

        logger.debug("Ruta encontrada con {} nodos", ruta.size());
        return ruta;
    }

    
    private List<Nodo> reconstruirRuta(Map<Long, Long> padres, Long destinoId) {
        List<Nodo> ruta = new ArrayList<>();
        Long nodoActualId = destinoId;

       
        while (nodoActualId != null) {
            Nodo nodo = obtenerNodo(nodoActualId).orElse(null);
            if (nodo != null) {
                ruta.add(0, nodo); 
            }
            nodoActualId = padres.get(nodoActualId);
        }

        return ruta;
    }

    @Override
    public String toString() {
        return "Grafo{" +
                "nodos=" + nodos.size() +
                ", nodoEntrada=" + (nodoEntrada != null ? nodoEntrada.getId() : "null") +
                '}';
    }
}