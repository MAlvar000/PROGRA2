import java.util.Arrays;
import java.util.stream.IntStream;

public class ProgramacionFuncional {
     public static long contarPrimos(int n){
        return IntStream.rangeClosed(1, n)// Crea el Stream del 1 al n
                .filter(ProgramacionFuncional::esPrimo)
                .count();
     }
      public static boolean esPrimo(int n) {
         if (n <= 1) return false;
             for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) return false;
             }
            return true;
    }

    public static void main(String[] args) {
        int n = 30;
        System.out.println("Resultados para N = " + n);
        System.out.println("-----------------------");
        System.out.println("Programacion Funcional: " + contarPrimos(n));
    }
}
