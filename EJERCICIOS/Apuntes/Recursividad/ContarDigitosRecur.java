package Apuntes.Recursividad;

public class ContarDigitosRecur {
    static int Contar(int n){
        if(n<10){
            return 1;
        }
        return 1 + Contar(n/10);
    }

    public static void main(String[] args) {
        System.out.println(Contar(124));
    }
}
