import java.util.*;
import java.util.stream.Collectors;

// 1. La clase Producto (El "molde")
class Producto {
    String nombre;
    String categoria;
    double precio;

    // El constructor DEBE tener este orden exacto
    public Producto(String nombre, String categoria, double precio) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre; 
    }
    public String getCategoria() { 
        return categoria; 
    }
    public double getPrecio() { 
        return precio; 
    }

    @Override
    public String toString() {
        return nombre + " (" + precio + "€)";
    }
}

public class EjemploTienda {
    public static void main(String[] args) {
        
        // 2. La lista (Fíjate: sin etiquetas 'nombre:', solo los valores)
        List<Producto> productos = Arrays.asList(
            new Producto("Portatil", "Electronica", 1200.0),
            new Producto("Ratón", "Electronica", 25.5),
            new Producto("Manzanas", "Alimentación", 3.2),
            new Producto("Pan", "Alimentación", 1.5),
            new Producto("Teclado", "Electronica", 45.0),
            new Producto("Leche", "Alimentación", 1.2)
        );

        // --- APLICANDO CONCEPTOS DEL PDF ---

        // 1. Agrupar (Uso de Collect) [cite: 263]
        Map<String, List<Producto>> agrupados = productos.stream()
            .collect(Collectors.groupingBy(Producto::getCategoria));
        
        System.out.println(" AGRUPADOS: " + agrupados);

        // 2. Sumar precios (Uso de Reduce) [cite: 252, 274]
        double total = productos.stream()
            .map(Producto::getPrecio) // Transformación [cite: 255]
            .reduce(0.0, Double::sum); // Reducción a un valor [cite: 252]

        System.out.println(" TOTAL: " + total + "€");

        // --- RETO: SUMAR TODO USANDO REDUCE ---
        double precioTotal = productos.stream()
            .map(Producto::getPrecio) // Extraemos solo los precios (Double) 
            .reduce(0.0, (subtotal, precio) -> subtotal + precio); // Sumamos todos 

        System.out.println(" El valor total del inventario es: " + precioTotal + "€");
    }
}