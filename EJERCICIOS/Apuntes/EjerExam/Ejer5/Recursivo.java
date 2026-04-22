public class Recursivo {
    public static boolean esPrimoRecursivo(int n, int divisor){
        if(n<=1){ //CASO BASE
            return false;
        }
        if(divisor >= n){
            return true;
        }
        if(n% divisor == 0){//CASO RECURSIVO
            return false;
        }else{
            return esPrimoRecursivo(n,divisor +1);
        }
    }
    public static void main(String[] args) {
        int numero  = 7;
        System.out.println("Recursivo " + esPrimoRecursivo(numero,2));
    }
}
