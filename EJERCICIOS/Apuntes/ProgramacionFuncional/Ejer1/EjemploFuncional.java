//"Encontrar los nombres de las personas mayores de 18 años, poner esos nombres en mayúsculas y ordenarlos alfabéticamente".

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Persona {
    private String nombre;
    private int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() { 
        return nombre; 
    }
    public int getEdad() { 
        return edad; 
    }
}

public class EjemploFuncional {
    public static void main(String[] args){

        List<Persona> personas = Arrays.asList(
            new Persona("Ana",25),
            new Persona("Luis",15),
            new Persona("Pedro",30),
            new Persona("Carmen",17),
            new Persona("Beatriz",22)
        );

        System.out.println("--- ESTILO TRADICIONAL (Imperativo) ---");
        List<String> nombresFiltrados = new ArrayList<>();
        for(Persona p : personas){
            if(p.getEdad() >=18){
                nombresFiltrados.add(p.getNombre().toUpperCase());
            }
        }
        
        nombresFiltrados.sort(String::compareTo);

        for(String nombre: nombresFiltrados){
            System.out.println(nombre);
        }

       System.out.println("\n--- ESTILO FUNCIONAL (Declarativo) ---");

        List<String> resultadoFinal = personas.stream()     // 1. Abrimos la "tubería"
            .filter(p-> p.getEdad()>=18)                    // 2. Dejamos pasar solo a los >= 18
            .map(p-> p.getNombre().toUpperCase())           // 3. Transformamos Persona a String (en mayúsculas)
            .sorted()                                       // 4. Ordenamos alfabéticamente
            .collect(Collectors.toList());                  // 5. Guardamos el resultado en una lista nueva

        resultadoFinal.forEach(System.out::println);        // Imprimimos el resultado usando un método funcional (forEach)
    }
}
