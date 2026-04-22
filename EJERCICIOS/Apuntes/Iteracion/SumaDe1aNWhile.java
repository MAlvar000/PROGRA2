package Apuntes.Iteracion;

import java.util.Scanner;

public class SumaDe1aNWhile {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Dame n: ");
        int n = sc.nextInt();

        int suma = 0;
        int i = 1;

        while (i<=n) {
                suma = suma + 1;
                i = i++;
        }

        System.out.println("La suma de 1 a " + n + " es: " + suma);
        sc.close();
    }
}
