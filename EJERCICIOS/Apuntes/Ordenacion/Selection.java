import java.util.Arrays; // Importamos esta librería para imprimir el array fácilmente

public class Selection {

    public static void seleccionDirecta(int[] arr) {
        int n = arr.length;
        
        // Vamos desde el primer elemento hasta el penúltimo
        for (int i = 0; i < n - 1; i++) {
            
            int min = i; // Suponemos temporalmente que el actual es el más pequeño
            
            // Buscamos si hay alguien aún más pequeño en el resto del array
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[min]) {
                    min = j; // Hemos encontrado un nuevo mínimo, guardamos su posición
                }
            }
            
            // Hacemos el "swap" (intercambio) entre la posición i y el mínimo que encontramos
            int temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }
    }

    // --- MÉTODO PRINCIPAL PARA EJECUTAR EL CÓDIGO ---
    public static void main(String[] args) {
        
        // 1. Metemos nuestros datos desordenados en un array
        int[] misDatos = {64, 25, 12, 22, 11, 90, 3};
        
        // 2. Imprimimos el array tal y como está al principio
        System.out.println("Array original: " + Arrays.toString(misDatos));
        
        // 3. Llamamos a nuestro algoritmo de ordenación y le pasamos los datos
        seleccionDirecta(misDatos);
        
        // 4. Imprimimos el array después de que el algoritmo haya hecho su magia
        System.out.println("Array ordenado:   " + Arrays.toString(misDatos));
    }
}