import java.util.*;

public class ContarPalbras {
    //CASO ITERATIVO
    public static void main(String[] args) {
        List<String> lista = Arrays.asList("Almendras", "casa", "Aguacate", "árbol", "Avión", "Ajedrez");

        System.out.println("--- RESULTADOS (Empieza por 'A' y > 5 letras) ---");
        System.out.println("Iterativo: " + contarPalabrasIterativo(lista));
        System.out.println("Recursivo: " + contarPalabrasRecursivo(lista, 0));
        System.out.println("Porgramacion Funcional: " + contarPalbrasFuncional(lista));
    }

    public static int contarPalabrasIterativo(List<String> palabras){
        int contador = 0;
        for(String p : palabras){
            if(p.toLowerCase().startsWith("a") && p.length() > 5){
                contador ++;
            }
        }
        return contador;
    }

    //CASO RECURSIVO
    public static int contarPalabrasRecursivo(List<String> palabras, int indice){
        if(indice == palabras.size()){  //CASO BASE
            return 0;
        }

        else{   //CASO RECURSIVO   
            String p = palabras.get(indice);
            if(p.toLowerCase().startsWith("a") && p.length() >5){
                return 1 + contarPalabrasRecursivo(palabras, indice +1);
            }else{
                return 0 + contarPalabrasRecursivo(palabras, indice +1);
            }
        }
    }

    // CASO PROGRAMACION FUNCIONAL
    public static long contarPalbrasFuncional(List<String> palabras){
        return palabras.stream()
                .filter(p -> p.toLowerCase().startsWith("a"))
                .filter(p -> p.length()>5)
                .count();
    }
    
}
