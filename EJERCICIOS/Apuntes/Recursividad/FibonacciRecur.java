package Apuntes.Recursividad;

public class FibonacciRecur {
    static int Fib(int n){
        if(n<=1){
            return n;
        }
        else{
            return Fib(n-1) + Fib(n-2);
        }
    }

    public static void main(String[] args){
        System.out.println(Fib(10));
    }
}
//es una serie infinita de números naturales (0, 1, 1, 2, 3, 5, 8, 13, 21...) donde cada término es la suma de los dos anteriores