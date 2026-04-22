public class Recursivo {
    
    public static int contarPrimos(int n){
        //CASO BASE
        if(n<=1){
            return 0;
        }
        //CASO RECURSIVO
        int actual = 0;
        if(esPrimo(n)){
            actual =1;
        } else{
            actual = 0;
        }
        return actual +contarPrimos(n-1);
    }
    public static boolean esPrimo(int n) {
         if (n <= 1) return false;
             for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) return false;
             }
            return true;
    }
    public static void main(String[] args) {
        int n = 30;
        System.out.println("Resultados para N = " + n);
        System.out.println("-----------------------");
        System.out.println("Recursivo: " + contarPrimos(n));
    }

}
