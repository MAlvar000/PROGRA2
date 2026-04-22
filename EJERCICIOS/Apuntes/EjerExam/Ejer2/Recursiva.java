import java.util.*;


public class Recursiva {
    public static int contarBecados(List<Double> notas, int indice ){
        //CASO BASE
        if(indice == notas.size()){
            return 0;
        }
        //CASO RECURSIVO
        else{
            if(notas.get(indice)>8.5){
                return 1 + contarBecados(notas, indice +1);
            } else{
                return 0 + contarBecados(notas, indice + 1);
            }
        }
    }
    public static void main(String[] args) {
        List<Double> notas = Arrays.asList(9.0, 5.5, 8.8, 7.2, 10.0, 4.0, 8.6);

        System.out.println("--- RESULTADOS ---");
        System.out.println("Recursivo: " + contarBecados(notas,0));
    }

}
