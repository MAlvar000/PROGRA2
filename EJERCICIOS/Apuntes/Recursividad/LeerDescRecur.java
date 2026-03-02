package Apuntes.Recursividad;

public class LeerDescRecur {
    static int Desc(int n){
        if(n==0){
            return n;
        } 
        System.out.println(n + " ");
        return Desc(n-1);
    }
    static int Asc (int n){
        if (n==0){
            return n;
        }
        Asc(n-1);
        System.out.println(n + " ");
        return n;
        }

    public static void main(String[] args) {
        System.out.println(Desc(5));
    }

    public static void main1(String[] args) {
        System.out.println(Asc(4));
    }
 }

