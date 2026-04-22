import java.util.Scanner;

public class Iterativo{

    public static int contarPrimos(int n){
        int contador = 0;
        for(int i = 0;i<=n; i++){
            if(esPrimo(i)){
                contador ++;
            }
        }
        return contador;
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
        System.out.println("Iterativo: " + contarPrimos(n));
    }
}