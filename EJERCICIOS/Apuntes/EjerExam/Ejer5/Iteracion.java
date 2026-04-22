public class Iteracion {
    public static boolean esPrimoIterativo(int n){
        if(n<=1){
            return false;
        }
        for(int i=2; i <=n; i++){
            if(n%i == 0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int numero  = 2;
        System.out.println("Iterativo: " + esPrimoIterativo(numero));
    }
}
