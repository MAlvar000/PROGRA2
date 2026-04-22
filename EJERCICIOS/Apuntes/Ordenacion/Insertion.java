import java.util.Arrays; // Necesario para imprimir el array fácilmente

public class Insertion {

    public static void insercionDirecta(int[] arr) {
        int n = arr.length;
        
        // Empezamos desde el segundo elemento (índice 1)
        for (int i = 1; i < n; i++) {
            
            int carta = arr[i]; // La carta que queremos colocar
            int j = i - 1;      // Comparar con las de la izquierda
            
            // Mientras la carta de la izquierda sea mayor, la movemos a la derecha
            while (j >= 0 && arr[j] > carta) {
                arr[j + 1] = arr[j]; 
                j--;                 
            }
            
            // Insertamos la carta en su hueco correcto
            arr[j + 1] = carta;
        }
    }

    // --- MÉTODO PARA EJECUTAR EL PROGRAMA ---
    public static void main(String[] args) {
        
        // Datos de prueba (puedes cambiarlos)
        int[] misCartas = {15, 3, 9, 1, 10, 8};
        
        System.out.println("Mano desordenada: " + Arrays.toString(misCartas));
        
        // Ejecutamos la inserción
        insercionDirecta(misCartas);
        
        System.out.println("Mano ordenada:    " + Arrays.toString(misCartas));
    }
}