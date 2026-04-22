import java.util.*;
import java.util.stream.Collectors;

    //Ejercicio 1
public class App {
    public static void main(String[] args) {
        String[] lista = {"mar", "sol", "montaña", "rio", "cielo"};
    }
    public static List<String> filtrarPorLongitud(List<String> lista, int n){
         return lista.stream().filter(x -> x.length() < 2).collect(Collectors.toList());
    }
    public static List<String> filtrarPorLongitud1(List<String> lista, int n){
        return lista.stream().filter(x -> x.length() > 6).collect(Collectors.toList());
    }
    public static List<String> filtrarPorLongitud2(List<String> lista, int n){
        return lista.stream().filter(x -> x.isEmpty()).collect(Collectors.toList());
    }
    public static List<String> filtrarPorLongitud3(List<String> lista, int n){
        return lista.stream().filter(x -> x.length() > 2).collect(Collectors.toList());
    }
    public static List<String> filtrarPorLongitud4(List<String> lista, int n){
        return lista.stream().map(x -> x.replace("mar", "sol")).collect(Collectors.toList());
    }
    public static List<String> filtrarPorLongitud5(List<String> lista, int n){
        return lista.stream().filter(x -> x.startsWith("m")).collect(Collectors.toList());
    }

}
