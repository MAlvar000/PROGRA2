package Entregas.Semana3;

import java.util.Random;

public class Analizador {

    public static void main(String[] args) {
        // Tamaños solicitados en el ejercicio
        int[] tamanios = {100, 1000, 10000};
        
        // Imprimir la cabecera de la tabla
        System.out.printf("%-15s | %-10s | %-20s | %-25s%n", 
                "Algoritmo", "N (Tamaño)", "Tiempo Real (ns)", "Comparaciones Teóricas");
        System.out.println("-".repeat(80));

        for (int n : tamanios) {
            // Generar array aleatorio
            int[] arrayBurbuja = generarArrayAleatorio(n);
            // Clonamos el mismo array para que la comparación sea justa
            int[] arraySeleccion = arrayBurbuja.clone(); 

            // Calculamos las comparaciones teóricas: N * (N - 1) / 2
            // Usamos 'long' para evitar desbordamiento con N muy grandes
            long comparacionesTeoricas = (long) n * (n - 1) / 2;

            // --- 1. Benchmarking de Burbuja ---
            long inicioBurbuja = System.nanoTime();
            ordenarBurbuja(arrayBurbuja);
            long finBurbuja = System.nanoTime();
            long tiempoBurbuja = finBurbuja - inicioBurbuja;

            System.out.printf("%-15s | %-10d | %-20d | %-25d%n", 
                    "Burbuja", n, tiempoBurbuja, comparacionesTeoricas);

            // --- 2. Benchmarking de Selección ---
            long inicioSeleccion = System.nanoTime();
            ordenarSeleccion(arraySeleccion);
            long finSeleccion = System.nanoTime();
            long tiempoSeleccion = finSeleccion - inicioSeleccion;

            System.out.printf("%-15s | %-10d | %-20d | %-25d%n", 
                    "Selección", n, tiempoSeleccion, comparacionesTeoricas);
            
            // Separador visual para cada bloque de tamaño N
            System.out.println("-".repeat(80));
        }
    }

    /**
     * Genera un array de enteros aleatorios del tamaño especificado.
     */
    public static int[] generarArrayAleatorio(int tamaño) {
        Random random = new Random();
        int[] array = new int[tamaño];
        for (int i = 0; i < tamaño; i++) {
            array[i] = random.nextInt(100000); // Rango arbitrario de 0 a 99999
        }
        return array;
    }

    /**
     * Implementación del Algoritmo de Burbuja (Bubble Sort)
     */
    public static void ordenarBurbuja(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Intercambiar elementos
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    /**
     * Implementación del Algoritmo de Selección (Selection Sort)
     */
    public static void ordenarSeleccion(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int min_idx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[min_idx]) {
                    min_idx = j;
                }
            }
            // Intercambiar el elemento mínimo encontrado con el primero
            int temp = arr[min_idx];
            arr[min_idx] = arr[i];
            arr[i] = temp;
        }
    }
}

