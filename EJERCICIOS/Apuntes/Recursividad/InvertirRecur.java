package Apuntes.Recursividad;

public class InvertirRecur {
    
    static String invertir(String s){
        if(s.length()<=1){ //El s.length(), devuelve la longitud del string, es decir, cuántos caracteres tiene.
            return s;
        }
        return invertir(s.substring(1)) + s.charAt(0); //El s.substring(1), devuelve una parte del string. Empiezan en 0.
    }                                                                   // El s.charAt(0),devuelve el carácter que está en una posición concreta del string.
    public static void main(String[] args) {
        System.out.println(invertir("Hola"));
    }
}
