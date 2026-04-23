package Ejercicio4;

import java.util.Arrays;

public class QuickSortComparison {

    // Estrategia 1: Primer elemento como pivote
    public static void quickSortFirst(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partitionFirst(arr, low, high);
            quickSortFirst(arr, low, pi - 1);
            quickSortFirst(arr, pi + 1, high);
        }
    }

    private static int partitionFirst(int[] arr, int low, int high) {
        int pivot = arr[low]; // Primer elemento
        int i = low + 1;
        for (int j = low + 1; j <= high; j++) {
            if (arr[j] < pivot) {
                swap(arr, i, j);
                i++;
            }
        }
        swap(arr, low, i - 1);
        return i - 1;
    }

    // Estrategia 2: Elemento central como pivote
    public static void quickSortMiddle(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partitionMiddle(arr, low, high);
            quickSortMiddle(arr, low, pi);
            quickSortMiddle(arr, pi + 1, high);
        }
    }

    private static int partitionMiddle(int[] arr, int low, int high) {
        int pivot = arr[low + (high - low) / 2]; // Elemento central
        int i = low - 1;
        int j = high + 1;
        while (true) {
            do { i++; } while (arr[i] < pivot);
            do { j--; } while (arr[j] > pivot);
            if (i >= j) return j;
            swap(arr, i, j);
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        int size = 10000;
        int[] sortedArray = new int[size];
        for (int i = 0; i < size; i++) sortedArray[i] = i;

        // Prueba con Primer Elemento
        int[] test1 = sortedArray.clone();
        long start = System.currentTimeMillis();
        try {
            quickSortFirst(test1, 0, test1.length - 1);
            System.out.println("Pivote Primer Elemento: " + (System.currentTimeMillis() - start) + "ms");
        } catch (StackOverflowError e) {
            System.err.println("Pivote Primer Elemento: ERROR (StackOverflow)");
        }

        // Prueba con Elemento Central
        int[] test2 = sortedArray.clone();
        start = System.currentTimeMillis();
        quickSortMiddle(test2, 0, test2.length - 1);
        System.out.println("Pivote Elemento Central: " + (System.currentTimeMillis() - start) + "ms");
    }
}
