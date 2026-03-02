package Apuntes.Recursividad;

public class FactorialRecursividad {
    
    static int fact(int n){
        if(n==0){           //caso base
            return 1;
        }
        else{               //caso recursivo
            return n * fact(n-1);
        } 
    }
    public static void main(String[] args) {//para dar  valor
        System.out.println(fact(4));
    }
}
