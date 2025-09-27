package com.walmart.go.config;

import com.walmart.go.model.*;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

/**
 * Componente que inicializa los datos simulados de la tienda al arranque de la aplicación.
 * Carga el grafo de la tienda, productos y sucursales en memoria.
 */
@Component
public class DataInitializer implements CommandLineRunner {
    
    private static final Logger logger = LoggerFactory.getLogger(DataInitializer.class);
    
    private Grafo grafoTienda;
    private List<Producto> productos;
    private List<Sucursal> sucursales;
    
    @Override
    public void run(String... args) throws Exception {
        logger.info("Iniciando carga de datos simulados...");
        
        inicializarGrafoTienda();
        inicializarProductos();
        inicializarSucursales();
        
        logger.info("Datos simulados cargados exitosamente:");
        logger.info("- Grafo con {} nodos", grafoTienda.getTamaño());
        logger.info("- {} productos disponibles", productos.size());
        logger.info("- {} sucursales configuradas", sucursales.size());
    }
    
    
    private void inicializarGrafoTienda() {
        logger.debug("Creando grafo de tienda con 25 nodos...");
        
        grafoTienda = new Grafo();
        
        
        crearNodos();
        
       
        establecerConexiones();
        
        logger.debug("Grafo de tienda creado con {} nodos", grafoTienda.getTamaño());
    }
    
   
    private void crearNodos() {
       
        grafoTienda.agregarNodo(new Nodo(1L, 0.0, 0.0, TipoNodo.ENTRADA));
        
        
        grafoTienda.agregarNodo(new Nodo(2L, 10.0, 5.0, TipoNodo.PASILLO));   
        grafoTienda.agregarNodo(new Nodo(3L, 20.0, 5.0, TipoNodo.PASILLO));   
        grafoTienda.agregarNodo(new Nodo(4L, 30.0, 5.0, TipoNodo.PASILLO));   
        grafoTienda.agregarNodo(new Nodo(5L, 10.0, 15.0, TipoNodo.PASILLO));  
        grafoTienda.agregarNodo(new Nodo(6L, 20.0, 15.0, TipoNodo.PASILLO));  
        grafoTienda.agregarNodo(new Nodo(7L, 30.0, 15.0, TipoNodo.PASILLO));  
        grafoTienda.agregarNodo(new Nodo(8L, 40.0, 5.0, TipoNodo.PASILLO));   
        grafoTienda.agregarNodo(new Nodo(9L, 40.0, 15.0, TipoNodo.PASILLO));  
        grafoTienda.agregarNodo(new Nodo(10L, 10.0, 25.0, TipoNodo.PASILLO)); 
        grafoTienda.agregarNodo(new Nodo(11L, 20.0, 25.0, TipoNodo.PASILLO)); 
        grafoTienda.agregarNodo(new Nodo(12L, 30.0, 25.0, TipoNodo.PASILLO)); 
        grafoTienda.agregarNodo(new Nodo(13L, 40.0, 25.0, TipoNodo.PASILLO)); 
        grafoTienda.agregarNodo(new Nodo(14L, 50.0, 15.0, TipoNodo.PASILLO));
        grafoTienda.agregarNodo(new Nodo(15L, 50.0, 25.0, TipoNodo.PASILLO)); 
        
        
        grafoTienda.agregarNodo(new Nodo(16L, 5.0, 10.0, TipoNodo.INTERSECCION));  
        grafoTienda.agregarNodo(new Nodo(17L, 25.0, 10.0, TipoNodo.INTERSECCION)); 
        grafoTienda.agregarNodo(new Nodo(18L, 45.0, 10.0, TipoNodo.INTERSECCION)); 
        grafoTienda.agregarNodo(new Nodo(19L, 15.0, 20.0, TipoNodo.INTERSECCION)); 
        grafoTienda.agregarNodo(new Nodo(20L, 35.0, 20.0, TipoNodo.INTERSECCION)); 
        
        
        grafoTienda.agregarNodo(new Nodo(21L, 5.0, 30.0, TipoNodo.DEPARTAMENTO));  
        grafoTienda.agregarNodo(new Nodo(22L, 15.0, 35.0, TipoNodo.DEPARTAMENTO)); 
        grafoTienda.agregarNodo(new Nodo(23L, 35.0, 35.0, TipoNodo.DEPARTAMENTO)); 
        grafoTienda.agregarNodo(new Nodo(24L, 45.0, 35.0, TipoNodo.DEPARTAMENTO)); 
        grafoTienda.agregarNodo(new Nodo(25L, 55.0, 30.0, TipoNodo.DEPARTAMENTO)); 
    } 
   
    
    private void establecerConexiones() {
        
        conectarNodos(1L, 16L); 
        
        
        conectarNodos(16L, 2L);  
        conectarNodos(16L, 5L);  
        conectarNodos(16L, 17L); 
        conectarNodos(16L, 19L); 
        
        
        conectarNodos(2L, 3L);   
        conectarNodos(3L, 4L);   
        conectarNodos(3L, 17L);  
        conectarNodos(4L, 8L);  
        
        
        conectarNodos(5L, 6L);   
        conectarNodos(6L, 7L);   
        conectarNodos(6L, 19L);  
        conectarNodos(7L, 9L);   
        
        
        conectarNodos(17L, 8L);  
        conectarNodos(17L, 9L);  
        conectarNodos(17L, 18L); 
        conectarNodos(17L, 20L); 
        
        
        conectarNodos(8L, 9L);   
        conectarNodos(9L, 18L);  
        
        
        conectarNodos(18L, 14L); 
        conectarNodos(18L, 20L); 
        
        
        conectarNodos(14L, 15L); 
        conectarNodos(15L, 25L); 
        
       
        conectarNodos(19L, 10L); 
        conectarNodos(19L, 11L); 
        conectarNodos(19L, 21L); 
        conectarNodos(19L, 22L); 
        
        
        conectarNodos(10L, 11L); 
        conectarNodos(11L, 12L); 
        
        
        conectarNodos(12L, 13L); 
        conectarNodos(13L, 20L); 
        
        
        conectarNodos(20L, 13L); 
        conectarNodos(20L, 15L); 
        conectarNodos(20L, 23L); 
        conectarNodos(20L, 24L); 
        
        
        conectarNodos(21L, 22L); 
        conectarNodos(22L, 23L); 
        conectarNodos(23L, 24L); 
        conectarNodos(24L, 25L); 
    }
    
    
    private void conectarNodos(Long nodoId1, Long nodoId2) {
        Nodo nodo1 = grafoTienda.obtenerNodo(nodoId1).orElse(null);
        Nodo nodo2 = grafoTienda.obtenerNodo(nodoId2).orElse(null);
        
        if (nodo1 != null && nodo2 != null) {
            double distancia = grafoTienda.calcularDistanciaEuclidiana(nodoId1, nodoId2);
            
            
            nodo1.agregarConexion(nodoId2, distancia);
            nodo2.agregarConexion(nodoId1, distancia);
        }
    }
    
   
    private void inicializarProductos() {
        logger.debug("Creando lista de 50 productos...");
        
        productos = new ArrayList<>();
        
       
        productos.add(new Producto(1L, "Arroz Blanco 1kg", "Arroz de grano largo", "Abarrotes", "7501234567890", 22.50, 25.50, "/images/arroz.jpg", 100, 2L));
        productos.add(new Producto(2L, "Frijoles Negros 500g", "Frijoles de la sierra", "Abarrotes", "7501234567891", 18.75, "/images/frijoles.jpg", 80, 2L));
        productos.add(new Producto(3L, "Aceite Vegetal 1L", "Aceite 100% vegetal", "Abarrotes", "7501234567892", 29.90, 32.90, "/images/aceite.jpg", 60, 2L));
        productos.add(new Producto(4L, "Sal de Mesa 1kg", "Sal refinada yodada", "Abarrotes", "7501234567893", 12.50, "/images/sal.jpg", 120, 3L));
        productos.add(new Producto(5L, "Azúcar Blanca 1kg", "Azúcar estándar refinada", "Abarrotes", "7501234567894", 22.30, "/images/azucar.jpg", 90, 3L));
        productos.add(new Producto(6L, "Harina de Trigo 1kg", "Harina para todo uso", "Abarrotes", "7501234567895", 17.80, 19.80, "/images/harina.jpg", 70, 3L));
        productos.add(new Producto(7L, "Pasta Espagueti 500g", "Pasta de sémola de trigo", "Abarrotes", "7501234567896", 15.60, "/images/pasta.jpg", 85, 4L));
        productos.add(new Producto(8L, "Atún en Agua 140g", "Atún en trozos", "Abarrotes", "7501234567897", 28.90, "/images/atun.jpg", 110, 4L));
        productos.add(new Producto(9L, "Salsa de Tomate 350g", "Salsa casera tradicional", "Abarrotes", "7501234567898", 16.40, "/images/salsa.jpg", 95, 4L));
        
        
        productos.add(new Producto(10L, "Leche Entera 1L", "Leche pasteurizada", "Lácteos", "7501234567899", 24.50, "/images/leche.jpg", 50, 5L));
        productos.add(new Producto(11L, "Yogurt Natural 1L", "Yogurt sin azúcar", "Lácteos", "7501234567900", 35.80, "/images/yogurt.jpg", 40, 5L));
        productos.add(new Producto(12L, "Queso Oaxaca 400g", "Queso fresco artesanal", "Lácteos", "7501234567901", 68.90, "/images/queso.jpg", 30, 5L));
        productos.add(new Producto(13L, "Mantequilla 200g", "Mantequilla sin sal", "Lácteos", "7501234567902", 45.20, "/images/mantequilla.jpg", 35, 6L));
        productos.add(new Producto(14L, "Crema Ácida 200ml", "Crema para cocinar", "Lácteos", "7501234567903", 28.70, "/images/crema.jpg", 45, 6L));
        productos.add(new Producto(15L, "Huevos Blancos 12pz", "Huevos frescos de granja", "Lácteos", "7501234567904", 42.30, "/images/huevos.jpg", 60, 6L));
        
        
        productos.add(new Producto(16L, "Pollo Entero 1.5kg", "Pollo fresco de granja", "Carnes", "7501234567905", 89.50, "/images/pollo.jpg", 25, 7L));
        productos.add(new Producto(17L, "Carne Molida 500g", "Carne de res molida", "Carnes", "7501234567906", 95.80, "/images/carne_molida.jpg", 20, 7L));
        productos.add(new Producto(18L, "Chuletas de Cerdo 1kg", "Chuletas frescas", "Carnes", "7501234567907", 125.60, "/images/chuletas.jpg", 15, 7L));
        productos.add(new Producto(19L, "Pescado Tilapia 800g", "Tilapia fresca", "Carnes", "7501234567908", 78.90, "/images/tilapia.jpg", 18, 7L));
        
       
        productos.add(new Producto(20L, "Audífonos Bluetooth", "Audífonos inalámbricos", "Electrónicos", "7501234567909", 299.00, "/images/audifonos.jpg", 12, 8L));
        productos.add(new Producto(21L, "Cable USB-C 1m", "Cable de carga rápida", "Electrónicos", "7501234567910", 89.50, "/images/cable.jpg", 25, 8L));
        productos.add(new Producto(22L, "Cargador Portátil 10000mAh", "Power bank universal", "Electrónicos", "7501234567911", 450.00, "/images/powerbank.jpg", 8, 8L));
        productos.add(new Producto(23L, "Memoria USB 32GB", "Memoria flash USB 3.0", "Electrónicos", "7501234567912", 189.90, "/images/usb.jpg", 15, 9L));
        productos.add(new Producto(24L, "Mouse Inalámbrico", "Mouse óptico inalámbrico", "Electrónicos", "7501234567913", 225.00, "/images/mouse.jpg", 10, 9L));
        productos.add(new Producto(25L, "Teclado USB", "Teclado estándar USB", "Electrónicos", "7501234567914", 189.00, "/images/teclado.jpg", 12, 9L)); 
       
      
        productos.add(new Producto(26L, "Detergente Líquido 1L", "Detergente concentrado", "Limpieza", "7501234567915", 45.80, "/images/detergente.jpg", 40, 10L));
        productos.add(new Producto(27L, "Jabón de Trastes 500ml", "Jabón antibacterial", "Limpieza", "7501234567916", 22.90, "/images/jabon_trastes.jpg", 55, 10L));
        productos.add(new Producto(28L, "Papel Higiénico 4 rollos", "Papel suave doble hoja", "Limpieza", "7501234567917", 38.50, "/images/papel.jpg", 65, 10L));
        productos.add(new Producto(29L, "Cloro 1L", "Desinfectante multiusos", "Limpieza", "7501234567918", 18.70, "/images/cloro.jpg", 50, 11L));
        productos.add(new Producto(30L, "Escoba con Recogedor", "Set de limpieza", "Limpieza", "7501234567919", 85.00, "/images/escoba.jpg", 20, 11L));
        productos.add(new Producto(31L, "Toallas de Papel 2 rollos", "Toallas absorbentes", "Limpieza", "7501234567920", 32.40, "/images/toallas.jpg", 45, 11L));
        
      
        productos.add(new Producto(32L, "Coca Cola 2L", "Refresco de cola", "Bebidas", "7501234567921", 28.50, "/images/coca.jpg", 80, 12L));
        productos.add(new Producto(33L, "Agua Natural 1.5L", "Agua purificada", "Bebidas", "7501234567922", 15.90, "/images/agua.jpg", 100, 12L));
        productos.add(new Producto(34L, "Jugo de Naranja 1L", "Jugo 100% natural", "Bebidas", "7501234567923", 35.60, "/images/jugo.jpg", 35, 12L));
        productos.add(new Producto(35L, "Cerveza Lager 355ml x6", "Pack de cervezas", "Bebidas", "7501234567924", 89.90, "/images/cerveza.jpg", 25, 13L));
        productos.add(new Producto(36L, "Té Verde 20 sobres", "Té natural antioxidante", "Bebidas", "7501234567925", 42.30, "/images/te.jpg", 30, 13L));
        productos.add(new Producto(37L, "Café Molido 500g", "Café 100% arábica", "Bebidas", "7501234567926", 78.50, "/images/cafe.jpg", 40, 13L));
        
        
        productos.add(new Producto(38L, "Pizza Congelada", "Pizza margarita familiar", "Congelados", "7501234567927", 65.90, "/images/pizza.jpg", 20, 14L));
        productos.add(new Producto(39L, "Helado Vainilla 1L", "Helado cremoso artesanal", "Congelados", "7501234567928", 58.70, "/images/helado.jpg", 15, 14L));
        productos.add(new Producto(40L, "Verduras Mixtas 1kg", "Mezcla de verduras congeladas", "Congelados", "7501234567929", 45.20, "/images/verduras.jpg", 25, 14L));
        productos.add(new Producto(41L, "Nuggets de Pollo 800g", "Nuggets empanizados", "Congelados", "7501234567930", 89.50, "/images/nuggets.jpg", 18, 15L));
        productos.add(new Producto(42L, "Papas Fritas 1kg", "Papas precocidas congeladas", "Congelados", "7501234567931", 52.80, "/images/papas.jpg", 22, 15L));
        
        
        productos.add(new Producto(43L, "Pan Blanco Rebanado", "Pan de caja integral", "Panadería", "7501234567932", 28.90, "/images/pan.jpg", 30, 21L));
        productos.add(new Producto(44L, "Bolillos 6 piezas", "Pan fresco del día", "Panadería", "7501234567933", 12.50, "/images/bolillos.jpg", 50, 21L));
        productos.add(new Producto(45L, "Pastel de Chocolate", "Pastel individual", "Panadería", "7501234567934", 45.00, "/images/pastel.jpg", 15, 21L));
        
       
        productos.add(new Producto(46L, "Paracetamol 500mg x20", "Analgésico y antipirético", "Farmacia", "7501234567935", 35.80, "/images/paracetamol.jpg", 40, 22L));
        productos.add(new Producto(47L, "Vitamina C 1g x30", "Suplemento vitamínico", "Farmacia", "7501234567936", 89.90, "/images/vitamina.jpg", 25, 22L));
        productos.add(new Producto(48L, "Alcohol en Gel 250ml", "Desinfectante para manos", "Farmacia", "7501234567937", 22.50, "/images/alcohol.jpg", 60, 22L));
        
       
        productos.add(new Producto(49L, "Tierra para Macetas 5kg", "Sustrato orgánico", "Jardín", "7501234567938", 65.00, "/images/tierra.jpg", 20, 25L));
        productos.add(new Producto(50L, "Semillas de Tomate", "Semillas orgánicas certificadas", "Jardín", "7501234567939", 18.90, "/images/semillas.jpg", 35, 25L));
        
        logger.debug("Lista de {} productos creada exitosamente", productos.size());
    }
    
    
    private void inicializarSucursales() {
        logger.debug("Creando lista de sucursales...");
        
        sucursales = new ArrayList<>();
        
        sucursales.add(new Sucursal(1L, "Walmart Supercenter Polanco", 
            "Av. Ejército Nacional 843, Polanco, CDMX", "Alta", 
            "/images/sucursal_polanco.jpg"));
        
        logger.debug("Lista de {} sucursales creada exitosamente", sucursales.size());
    }
    
    
    
    public Grafo getGrafoTienda() {
        return grafoTienda;
    }
    
    public List<Producto> getProductos() {
        return productos;
    }
    
    public List<Sucursal> getSucursales() {
        return sucursales;
    }
}