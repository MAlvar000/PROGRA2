import java.util.ArrayList;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class App {
    public static void main(String[] args) throws Exception {
        ArrayList<Integer> al = new ArrayList<>();
        ArrayList<A> al2 = new ArrayList<>();

        al.add(1);
        al.add(2);

        Stream<Integer> stream1 = al.stream(); // Stream<Integer>
        Stream<A> stream2 = al2.stream();

        stream2.map(a -> {
            a.x++;
            a.y.charAt(0);
            return a;
        }).forEach(a -> { }); // terminal para cerrar el Stream (si no, te queda colgado)

        // Metodo 2 - of - Incluye lo que esta entre parentesis
        IntStream.of(1, 2, 3);
        DoubleStream.of(2.3, 1.2);

        // Metodo 3 - range - Desde el primer parametro hasta el segundo -1
        IntStream.range(1, 7);
        // DoubleStream.range();

        // metodo 4- iterate/limit --> Genera numero a partir de una funcion anonima
        IntStream.iterate(0, (x) -> {
            x += 1;
            return x;
        }).limit(5);

        // Tus apuntes "nuevo" (no pueden ir fuera de un método en Java)
        ejemplos();
    }

    // nuevo:
    // funcion forEach() --> Su requerimiento es una funcion anonima que devuelva VOID - Acaba el Stream
    static void ejemplos() {

        IntStream.range(1, 11).forEach(x -> {
            System.out.println(x);
        });

        // funcion map() --> Su requerimiento es una funcion anonima que devuelva ? - No acaba el Stream
        // ? es el tipo del Stream - El tipo que asumimos para x
        // Modifica los elementos
        IntStream.range(1, 11).map(x -> x + 1).forEach(x -> {
            System.out.println(x);
        });

        // funcion filter() - Su requerimiento es una funcion anonima que devuelva boolean - No acaba el Stream
        // Si el booleano es true, el elemento sigue
        // Si el booleano es false, el elemento muere
        IntStream.range(1, 11).filter(x -> {
            return x < 5;
        }).forEach(x -> {
            System.out.println(x);
        });

        // funcion reduce() - Su requerimiento es una funcion con dos paramentro, y que devuelva ? - Acaba el Stream
        // ? es el tipo del Stream - El tipo que asumimos para x e y
        // agrupar todos los elementos mediante alguna formula o similar y que solo quede 1
        // IntStream -> al hacer que reduce -> Integer

        System.out.println(IntStream.range(1, 11).reduce((x, y) -> {
            return x + y;
        }));


        //otras funciones
        //max(), count(), distinct(), sorted(), toArray()
        System.out.println(
            IntStream.range(1,11).max() 
        );

    }
}

class A {
    int x = 0;
    String y = "hola";
}
