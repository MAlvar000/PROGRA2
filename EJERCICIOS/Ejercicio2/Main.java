package Ejercicio2;


import java.util.Scanner;
public class Main {
    // Función recursiva
    public static int contarDigito(int numero, int digitoBuscado) {
        // Caso base
        if (numero == 0) {
            return 0;
        }

        int ultimaCifra = numero % 10;
        int suma = (ultimaCifra == digitoBuscado) ? 1 : 0;

        // Llamada recursiva con el resto del número
        return suma + contarDigito(numero / 10, digitoBuscado);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce un número: ");
        int numero = sc.nextInt();

        System.out.print("Introduce el dígito a buscar (0-9): ");
        int digito = sc.nextInt();

        // Si el número es negativo, lo pasamos a positivo
        numero = Math.abs(numero);

        // Caso especial: si el número es 0
        if (numero == 0 && digito == 0) {
            System.out.println("El dígito 0 aparece 1 vez.");
        } else {
            int resultado = contarDigito(numero, digito);
            System.out.println("El dígito " + digito + " aparece " + resultado + " veces.");
        }

        sc.close();
    }
}

