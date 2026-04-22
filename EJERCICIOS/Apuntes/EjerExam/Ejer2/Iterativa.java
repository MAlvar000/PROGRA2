import java.util.Arrays;
import java.util.List;

public class Iterativa{
    public static int contarBecados(List<Double> notas){
        int contador = 0;
        for( Double nota : notas){
            if(nota > 8.5){
                contador ++;
            }
        }
        return contador;
    }
    public static void main(String[] args) {
        List<Double> notas = Arrays.asList(9.0, 5.5, 8.8, 7.2, 10.0, 4.0, 8.6);

        System.out.println("--- RESULTADOS ---");
        System.out.println("Iterativo: " + contarBecados(notas));
    }
   
}