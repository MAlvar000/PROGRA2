import java.util.stream.IntStream;
public class Streams {
    public static boolean esPrimoStreams(int n){
        if(n <= 1){
            return false;
        }
        return IntStream.range(2,n)
                        .filter(divisor -> n % divisor==0)
                        .count() ==0;
    }
    public static void main(String[] args) {
        int numero  = 7;
        System.out.println("Streams:  " + esPrimoStreams(numero));
    }
}
