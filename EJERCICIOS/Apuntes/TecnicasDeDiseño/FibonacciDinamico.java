//Con divide y venceras no se puede y se haria con programacion dinamica.

public class FibonacciDinamico {
    public static int calcular(int n){
        
        if(n<=1){
            return n;
        }
        //Memoria
        int[] tabla = new int[n+1];

        tabla[0] = 0;
        tabla[1] = 1;

        for(int i = 2; i<=n; i++){
            tabla[i] = tabla[i-1] + tabla[i-2];
        }

        return tabla[n];
    }

    public static void main(String[] args) {
        int n = 10;
        System.err.println("Fibonacci de " + n + " es: " + calcular(n));
    }
}
