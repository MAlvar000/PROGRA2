//Tu tarea: Debes contar cuántos productos de la categoría "Electrónica" tienen un stock inferior a 5 unidades.
import java.util.*;
import java.util.stream.*;

class ProductoExam{
    
    String nombre;
    String categoria;
    int cantidad;

    public ProductoExam (String nombre,String categoria, int cantidad){
        this.nombre = nombre;
        this.categoria = categoria;
        this.cantidad = cantidad;
    }

    public String getNombre(){
        return nombre;
    }
    public String getCategoria(){
        return categoria;
    }
    public int getCantidad(){
        return cantidad;
    }
}
public class EjerMochila {

    public static void main(String[] args) {
        List<ProductoExam> lista = new ArrayList<>();
        lista.add(new ProductoExam("Teclado", "Electrónica", 2));
        lista.add(new ProductoExam("Ratón", "Electrónica", 10));
        lista.add(new ProductoExam("Monitor", "Electrónica", 3));   
        lista.add(new ProductoExam("Silla", "Muebles", 1));
        lista.add(new ProductoExam("Móvil", "Electrónica", 4));

        System.out.println("--- ANÁLISIS DE STOCK (Electrónica < 5) ---");
        System.out.println("Iterativo: " + contarReponerIterativo(lista));
        System.out.println("Recursivo: " + contarReponerRecursivo(lista, 0));
        System.out.println("Programacion funcional: " + contarReponerFuncional(lista));
    }

    //CASO ITERATIVO
    public static int contarReponerIterativo(List<ProductoExam> productos){
        int contador= 0;
        for(ProductoExam p : productos){
            if(p.getCategoria().equals("Electrónica") && p.getCantidad() < 5){
                contador ++;
            }
        }
        return contador;
    }

    //CASO ITERATIVO
    public static int contarReponerRecursivo(List<ProductoExam> productos, int indice){
        if(indice == productos.size()){ //CASO BASE
            return 0;
        }

        else{   //CASO RECURSIVO
            ProductoExam p = productos.get(indice);
            if(p.getCategoria().equals("Electrónica") && p.getCantidad() < 5){
                return 1 + contarReponerRecursivo(productos, indice +1);
            }else{
                return 0 + contarReponerRecursivo(productos, indice+1);
            }
        }
    }

    //CASO PROGRAMACION FUNCIONAL
    public static long contarReponerFuncional(List<ProductoExam> productos){
        return productos.stream()
                .filter(p -> p.getCategoria().equals("Electrónica"))
                .filter(p -> p.getCantidad() < 5)
                .count();
    }
}
