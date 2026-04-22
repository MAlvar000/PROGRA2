import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Lambda {
    public static void main(String[] args) {
        
        List<String> lista = Arrays.asList("mar", "sol", "montaña", "rio", "cielo");
        System.out.println(filtrarPorLongitud(lista, 4));
        System.out.println(filtrar(lista, x -> x.contains("o")));
    }
    //caso 1
   public static List<String> filtrarPorLongitud(List<String> lista, int n) {
        return lista.stream().filter(x -> x.length() >= 4).collect(Collectors.toList());
   }
   //caso 2
   public static List<String> filtrar(List<String> lista, Predicate<String> predicado) {
        return lista.stream().filter(x -> x.contains("o")).collect(Collectors.toList());
   }
}
