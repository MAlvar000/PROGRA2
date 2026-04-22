import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class App {

    public static void main(String[] args) {
        
        List<String> lista = Arrays.asList("mar", "sol", "montaña", "rio", "cielo");
        System.out.println(filtrarPorLongitud(lista, 4));
        System.out.println(filtrar(lista, x -> x.contains("o")));
    }
    //caso 1
    public static List<String> filtrarPorLongitud(List<String> lista, int n) {
        if (lista.isEmpty()) {
            return new ArrayList<>();
        }

        String primero = lista.get(0);
        List<String> resultado = filtrarPorLongitud(lista.subList(1, lista.size()), n);

        if (primero.length() >= n) {
            resultado.add(0, primero);
        }

        return resultado;
    }
    //caso 2
    public static List<String> filtrar(List<String> lista, Predicate<String> predicado) {
        if (lista.isEmpty()) {
            return new ArrayList<>();
        }

        String primero = lista.get(0);
        List<String> resultado = filtrar(lista.subList(1, lista.size()), predicado);

        if (predicado.test(primero)) {
            resultado.add(0, primero);
        }

        return resultado;
    }
    
}
