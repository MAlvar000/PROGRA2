//es cuando una funcion se llama a si misma para resolver un problema
// el caso base, es el caso mas simple. Ahi no se vuelve a llamar a la funcion
// y el paso recursivo es la parte donde se llama asi mismo con un priblema mas pequeño

package Apuntes.Recursividad;

public class Recursividad {
    static void cuentaAtras(int n){
        if(n==0){                           //caso base
            System.out.println("Finn");
        }
        else{                             //paso recursivo  
            System.out.println(n);
            cuentaAtras(n-1);             //problema mas pequeño
        }
    }
    
}
//La recursividad es una técnica donde una función se llama a sí misma para resolver un problema dividiéndolo en versiones
// más pequeñas del mismo problema. Para que funcione, siempre tiene que existir un caso base que detenga las llamadas y un
// paso recursivo que acerque el problema a ese caso base. Ejemplos típicos son factorial, Fibonacci y Torres de Hanoi.