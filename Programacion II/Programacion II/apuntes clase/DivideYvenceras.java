
public class DivideYvenceras {
    public static int DivideVenceras(int inicio,int fin,int buscando,int[]array){
        if(fin - inicio <= 1){  
            return -1;
        }
        if(fin-inicio == 1){
            if(buscando == array[inicio]){
                return inicio;
            }
            return -1;
        }
        int medio = (inicio+fin)/2;

        System.out.println("busco de " + inicio + " hasta " + medio + " y de " + medio + " hasta " + fin);

        int busqIzq = DivideVenceras(inicio, medio, buscando, array);
        int busqDer = DivideVenceras(medio, fin, buscando, array);

        if(busqIzq !=-1){
            return busqIzq;
        }
        if(busqDer !=-1){
            return busqDer;
        }
        return -1;  
    }
}
