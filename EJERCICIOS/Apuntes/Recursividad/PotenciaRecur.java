package Apuntes.Recursividad;

public class PotenciaRecur {
    
    static int potencia(int n,int a){
        if(n==0){
            return 1;
        }
        else{
            return a*potencia(a,n-1);
        }
    }

    public static void main(String[] args) {
        System.out.println(potencia(6, 2));
    }
}
