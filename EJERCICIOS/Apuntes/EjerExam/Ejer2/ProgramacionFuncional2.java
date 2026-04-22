import java.util.Arrays;
import java.util.List;

public class ProgramacionFuncional2 {
    public static long contarBecados(List<Double> notas){
        return notas.stream()
                .filter(n -> n>8.5)
                .count();
    }
    public static void main(String[] args) {
            List<Double> notas = Arrays.asList(9.0, 5.5, 8.8, 7.2, 10.0, 4.0, 8.6);
    
            System.out.println("--- RESULTADOS ---");
            System.out.println("Programacion Funcional: " + contarBecados(notas));
        }
}
