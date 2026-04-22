public class ComprobacionDinamica {

    // Busqueda DyV - Auxiliar - Vale para arrays desordenados - O(n)
    public static int DivideYVenceras(int inicio, int fin, int buscando, int[] array) {
        // Parte 0 - Condicion de fin
        if(fin - inicio <= 0) {
            return -1;
        }
        if(fin - inicio == 1) {
            if(buscando == array[inicio]){
                return inicio;
            }
            return -1;
        }
        
        // 1º parte dividir el problema
        int medio = (fin + inicio) / 2;

        System.out.println("busco de " + inicio + " hasta " + medio + " y de " + medio + " hasta " + fin);
        
        
        // 2º parte - llamadas recursivas
        int busq_izq = DivideYVenceras(inicio, medio, buscando, array);
        int busq_dch = DivideYVenceras(medio, fin, buscando, array);
        
        
        // 3ª parte - juntar las respuestas
        if(busq_izq != -1) {
            return busq_izq;
        }
        if(busq_dch != -1) {
            return busq_dch;
        }

        return -1;
    }
}
