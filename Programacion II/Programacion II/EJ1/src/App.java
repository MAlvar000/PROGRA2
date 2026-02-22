import java.util.stream.*;
//suma de todos los impares hasta N
public class App {
    public static void main(String[] args) throws Exception {
        IntStream.range(0,16).filter(x -> {
            return x/2 =! 1;
        }).forEach(x -> {
            System.out.println(x);
        });
    }
}
