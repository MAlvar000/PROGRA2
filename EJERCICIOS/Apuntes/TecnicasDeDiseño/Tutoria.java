import java.util.ArrayList;
import java.util.stream.*;

class Main {
    public static void main(String[] args) {
        
        int N = 67;
        
        
        // Complejidad en jambda -> sacar num repeticiones -> ese es salvo excepciones
        IntStream.range(1,N+1)  // Define num rep -> N
                 .map((x) -> x*2)            // N veces
                 .reduce(0, (x,y) -> x + y); // N veces
        // O(3N) -> O(N)
        
        IntStream.range(1,N+1) //
                 .filter(x == 1)             // 1 veces
                 .map((x) -> x*2)            // 1 (N) veces
                 .reduce(0, (x,y) -> x + y); // 1 (N) veces
        
        IntStream.iterate(1, (x) -> x * 2)   //
                 .filter(x -> x < 10)        // log_2 (N) veces
                 .map((x) -> x*2)            // log_2 (N) veces
                 .reduce(0, (x,y) -> x + y); // log_2 (N) veces
        // O(1) -> O(1)
        
        // Cuidado con filter, limit, findAny()
         IntStream.iterate(1, (x) -> x * 2)
                  .findAny();  // Bomba de relojeria
        // O(1)
                    
        
        
        int[] array = {1,3,4,6,7,9,10,14,18};
        //System.out.println(busquedaLineal(array, 3));

        
        int[] problema = {1,4,2,4,3,1,2,3,1,3,3,2};
        System.out.println(VorazSaltos(problema));
        
        // solo puedo saltar lo que indique el numero donde estoy o menos
        // minimizar numero de saltos
        
        // Fuerza Bruta -> Pruebo todo
        // Pruebo solo saltar 1: {1,1,1,1,1,1,1,1,1,1,1,1} - 11 saltos 
        // Pruebo solo saltar 1 y 2 al final: {1,1,1,1,1,1,1,1,1,1,2,1} - 11 saltos 
        // Pruebo solo saltar 1 y 3 al final: {1,1,1,1,1,1,1,1,1,1,3,1} - 11 saltos 
        // Pruebo solo saltar 1 y 2 en antep: {1,1,1,1,1,1,1,1,1,2,1,1} - 10 saltos 
        // ...
        // Fuerza Bruta -> Consigue una solucion a cambio de tiempos muy elevados y mucha memoria -> Si no me queda otra
        
        
        // Algoritmos voraces -> Elige la opción "óptima" en cada paso -> A corto plazo, elige la opción que maximiza o minimiza un criterio.
        // Intento maximizar el salto que doy
        // {"1",4,2,4,3,1,2,3,1,3,3,2} -> maximo 1 
        // {1,"4",2,4,3,1,2,3,1,3,3,2} -> maximo 4
        // {1,4,2,4,3,"1",2,3,1,3,3,2} -> maximo 1
        // {1,4,2,4,3,1,"2",3,1,3,3,2} -> maximo 2
        // {1,4,2,4,3,1,2,3,"1",3,3,2} -> maximo 2
        // {1,4,2,4,3,1,2,3,1,"3",3,2} -> maximo 1
        // {1,4,2,4,3,1,2,3,1,3,3,"2"} -> maximo 3
        // Saltos : 6 - Relativamente optima (Optima es 5) - 7 calculos
        // Algoritmos voraces -> Elige la opcion más rápida que da un "óptimo" a corto plazo, incluso si hubiese una solucion mejor a largo plazo si elijo una opción peor ahora.
        
        
        
        // Programacion dinamica -> Utilizar memoria para calculos ya hechos
        // Top-Down -> Recursiva con memoizacion -> es recursiva y cada calculo que haga lo guardo para no hacerlo otra vez
        // PD Top-Down es un arbol de decisiones - se ramifica
        // Empezariamos en el final y probariamos que saltos llegan al final
        // {1,4,2,4,3,1,2,3,1,"3","3",2}; // Llegan al 2 -> Lanzamos llamada recursiva con esos dos casos
            // {1,4,2,4,3,1,2,3,1,3,"3"} -> 1,4,2,4,3,1,2,3,1,"3",3} ->Ya esta hecho (memoizado)
            // {1,4,2,4,3,1,2,3,1,"3"} -> Memoizo
            
        
        // Bottom-Up -> Iterativo con tabulacion -> siempre es iterativo y va creado una tabla con el criterio a minimizar o maximizar (num saltos) para calcular ese criterio en cada paso en funcion de los anteriores
        //        {1,"4", 2, 4, 3, 1, 2, 3, 1, 3, 3, 2};
        // TABLA: [0,99, 99,99,99,99,99,99,99,99,99,99]
        
        //        {1,"4", 2, 4, 3, 1, 2, 3, 1, 3, 3, 2};
        // TABLA: [0, 1, 99,99,99,99,99,99,99,99,99,99]
        
        //        {1, 4, "2", 4, 3, 1, 2, 3, 1, 3, 3, 2};
        // TABLA: [0, 1,  2, 99,99,99,99,99,99,99,99,99]
        
         //        {1, 4, 2, "4", 3, 1, 2, 3, 1, 3, 3, 2};
        // TABLA: [0, 1,  2,  2, 99,99,99,99,99,99,99,99]
        // Obtengo una solución optima al final de la tabla
        
        // PD en general -> Solo se puede hacer si existe optimalidad de Bellman: que la solución final esté compuesta por sub-soluciones óptimas en cada paso - Si cojo el problema y lo reduzco a un problema más pequeño -> la solución de ese problema pequeño es parte de la solución del grande.
        
        
        
        // Backtracking -> Es recursivo recursivo pero puede recular si va por un camino incorrecto. Debe existir "un camino incorrecto" -> por ejemplo en laberintos o en resolucion de sudokus.
        // Backtracking -> Encuentra una solucion siempre (si existe) pero es muy ineficiente y si hay varias soluciones, va a encontrar 1, la primera
    }
    
    // Backtracking - Recursivo
    public static int BacktrackingSaltos(int[] array, int pos, int n_saltos) {
        // Caso equivocado
        if(pos > array.length) {
            return -1;
        }
        // Caso fin -> He encontrado la solucion
        if(pos == array.length) {
            return n_saltos;
        }
        
        // Si no es cierto -> tengo que seguir
        // Debo poder recular
        // Generalmente hay una serie de opciones
        
        for (int salto = 1; salto <= array[pos]; salto++) {
            // Pruebo la opcion
            // Puede ser el final o tener que recular
            int solucion = BacktrackingSaltos(array, pos + salto, n_saltos + 1) ;
            
            if (solucion == -1) {
                // Hay que recular.
                // Tal y como esta hecho no tengo que hacer mas
                // se encarga el bucle for
            }
            else {
                return solucion; // He encontrado solucion
            }
        }
        
        return -1; // SI ninguna opcion vale, tengo que recular
    }
    
    
    
    
    // Algoritmo voraz 
    public static int VorazSaltos(int[] array) {
        int pos = 0;
        int num_saltos = 0;

        while(pos < array.length) {
            // Elegir esa opcion
            pos += array[pos]; // esta incluido mentalmente - ver opciones y elegir el maximo
            num_saltos++;
        }

        return num_saltos;
    }
    public static int VorazSaltosExplicacion(int[] array) {
        int pos = 0;
        int num_saltos = 0;
         
        while(pos < array.length) {
            // Sacar opciones
            ArrayList<Integer> opciones = new ArrayList<>();
            for (int i = 1; i <= array[pos]; i++) {
                opciones.add(i);
            }
            System.out.println(opciones);
            
            // Optimizo mis opciones segun un criterio
            // Maximo de mis opciones
            int max = Integer.MIN_VALUE;
            for(int elem : opciones) {
                if(max < elem) {
                    max = elem;
                }
            }
            System.out.println(max);
            
            // Elegir esa opcion
            pos += max;
            num_saltos++;
        }

        return num_saltos;
    }

    
    // Cabecera no se puede cambiar
    public static int busquedaBinaria(int[] array, int buscando) {
        return busquedaBinariaAux(0, array.length, buscando, array);
    }
    
    // Busqueda lineal - O(n)
    public static int busquedaLineal(int[] array, int buscando) {
        int indice_encontrado = -1;
        
        for (int i = 0; i < array.length; i++) {
            if(buscando == array[i]) {
                indice_encontrado = i;
            }
        }
        return indice_encontrado;
    }
    
    // Busqueda binaria - Auxiliar - Solo para arrays ordenados - O(log(n))
    public static int busquedaBinariaAux(int inicio, int fin, int buscando, int[] array) {
        // Parte 0 - Condicion de fin
        if(fin - inicio <= 0) {
            return -1;
        }
        if(fin - inicio == 1) {
            if(buscando == array[inicio]){
                return inicio;
            }
            return -1;
        }
        
        // 1º parte dividir el problema
        int medio = (fin + inicio) / 2;

        System.out.println("busco de " + inicio + " hasta " + medio + " y de " + medio + " hasta " + fin);
        
        // 2º parte - llamadas recursivas
        int busqueda = -1;
        
        if(buscando <= array[medio]) {
            busqueda = busquedaBinariaAux(inicio, medio, buscando, array);
        }
        else {
            busqueda = busquedaBinariaAux(medio, fin, buscando, array);
        }
        
        // 3ª parte - juntar las respuestas
        return busqueda;
    }
    
    
    
    // Busqueda DyV - Auxiliar - Vale para arrays desordenados - O(n)
    public static int DivideYVenceras(int inicio, int fin, int buscando, int[] array) {
        // Parte 0 - Condicion de fin
        if(fin - inicio <= 0) {
            return -1;
        }
        if(fin - inicio == 1) {
            if(buscando == array[inicio]){
                return inicio;
            }
            return -1;
        }
        
        // 1º parte dividir el problema
        int medio = (fin + inicio) / 2;

        System.out.println("busco de " + inicio + " hasta " + medio + " y de " + medio + " hasta " + fin);
        
        
        // 2º parte - llamadas recursivas
        int busq_izq = DivideYVenceras(inicio, medio, buscando, array);
        int busq_dch = DivideYVenceras(medio, fin, buscando, array);
        
        
        // 3ª parte - juntar las respuestas
        if(busq_izq != -1) {
            return busq_izq;
        }
        if(busq_dch != -1) {
            return busq_dch;
        }

        return -1;
    }
}
    
    // ORDENACION
    
    // Seleccion - Elegir el minimo para un sub-array y colocarlo al principio  [6, 8, "2"] ->  [2, 8, 6] -> [2, [8, "6"]] -> etc
    
    // Burbuja - Trocar los numeros desordenados (izq mayorque dcho)
    // [6, 8, 2] -> [6, 2, 8] el 8 esta colocado -> [[6,2] , 8] ->
    
    // Insercion - Ordena sub arrays y va aumentando su tamaño
    // [6, 8, 2, 3, 5] -> [6] tam 1 -> [6, 8] 6 < 8 tam 2 -> [6,8], 2 -> [2, 6, 8]
    
    // MergeSort - Divide el array en trozos y luego los junta ordenados
    // [1,2,4,5]
    // [4], [1], [2], [5]
    // [1,4], [2,5]
    // [1,2,4,5]
    
    // QuickSort - Elige un numero (normalmente el del medio) y coloca los numeros menores a la izq y los mayores a la decha. Ese numero queda colocado.
    // [6, 8, 2, "3", 5] -> [2], "3", [6, 8, 5] -> repito 
    
    
    //               Mejor caso    \     Peor caso
    // Seleccion        Siempre tarda lo mismo (O(N²)) 
    //                   Mismo num de comparaciones
    //                   Mismo num de intercambios
    
    // Burbuja          Siempre tarda lo mismo (O(N²)) 
    //                   Mismo num de comparaciones
    //               Si estan ordenados, 0 intercambios
    //        Si está ordenado de mayor a menor N² intercambios
    
    // Insercion        Siempre tarda lo mismo (O(N²)) 
    //               Si estan ordenados, N-1 comparaciones
    //        Si está ordenado de mayor a menor N² comparaciones
    //               Si estan ordenados, 0 intercambios
    //        Si está ordenado de mayor a menor N² intercambios
    
    // MergeSort        Siempre tarda lo mismo (O(N*log(N)) 
    //                   Mismo num de comparaciones
    //               No hace intercambios, hace sustituciones
    //                   Mismo num de sustituciones
    
    // QuickSort     Puede tardar O(N*log(N)) o O(N²)
    //                   Depende del pivote (numero elegido)
    //                   Peor caso - elegir un numero que sea el min o max
    //                   Mejor caso - elegir el del medio
    
    
    
    
    
    
    
    
    
    

