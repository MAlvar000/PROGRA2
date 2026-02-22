package clase2;

import java.util.stream.IntStream;

public class Ejercicios {
     // 1) Suma de los primeros N naturales (1..N) usando IntStream.range + sum
     static long sumarPrimerosN(int n){
        return IntStream.range(1, n+1).asLongStream().sum();
     }
   //public static long sumarPrimerosN(int n){
     // Int.Stream.range(1,n+1.reduce(0,(x,y) -> {return x*y;});)
   //Hecho de otra forma 

   // 2)Imprimir por pantalla de 1 a N
   public static long imprimir1aN (int n){
    IntStream.range(1,n+1).forEach(x->{ 
        });
        System.out.println("----------");

        IntStream.iterate(n, (x) -> {
            x -= 1;
            return x;
        }).limit(n).forEach(x -> {
            System.out.println(x);
        });
        return n;
   }

   public static int productoEscalar(int[] n, int[]v){
       return IntStream
       .range(0,n.length)
       .map(i -> n[i]*v[i])
       
   }    
} 
