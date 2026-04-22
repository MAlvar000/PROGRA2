package Apuntes.Iteracion;

import java.util.Scanner;

public class SumaDe1aN {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in); // Esto es para que pueda leer el valor que le metemos nst desde la terminal (n).

        System.out.println("Dame n: ");
        int n = sc.nextInt(); // Guarda el numero de n.

        int suma = 0; // Acumulador (empieza en 0 porque aún no sumaste nada).

        for(int i = 1 ; i<=n; i++){
            suma = suma +i;
        }

        System.out.println("La suma de 1 a " + n + " es : " + suma);

        sc.close();
    }
}
