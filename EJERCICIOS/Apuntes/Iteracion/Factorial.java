//for: cuando sabes cuántas veces
//for (inicializacion; condicion; actualizacion) 


package Apuntes.Iteracion;

public class Factorial {

    static long factorial(int n){
        long f = 1;
        for(int i = 1; i<=n; i++){
            f = f *i;
        }
        return f;
    }
    public static void main(String[] args) {
        System.out.println(factorial(4));
    }
}