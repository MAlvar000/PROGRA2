package Apuntes.Recursividad;

public class SumaHastaNRecur {
    
    static int SumaN(int n){
        if(n==1){               //caso base
            return 1;
        }
        else{                  //paso
            return n + SumaN(n-1);
        }
    }

    public static void main(String[] args) {
        System.out.println(SumaN(4));
    }
}
