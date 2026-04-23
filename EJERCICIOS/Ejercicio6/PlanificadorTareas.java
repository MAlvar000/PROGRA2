package Ejercicio6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Actividad {
    String nombre;
    int inicio;
    int fin;

    public Actividad(String nombre, int inicio, int fin) {
        this.nombre = nombre;
        this.inicio = inicio;
        this.fin = fin;
    }

    @Override
    public String toString() {
        return String.format("%s (%d:%d)", nombre, inicio, fin);
    }
}

public class PlanificadorTareas {

    public static List<Actividad> seleccionarActividades(List<Actividad> actividades) {
        if (actividades.isEmpty()) return new ArrayList<>();

        // PASO 1: Ordenar actividades por tiempo de fin (Estrategia Greedy)
        Collections.sort(actividades, Comparator.comparingInt(a -> a.fin));

        List<Actividad> seleccionadas = new ArrayList<>();
        
        // Seleccionamos la primera actividad (la que termina antes)
        Actividad ultimaSeleccionada = actividades.get(0);
        seleccionadas.add(ultimaSeleccionada);

        // PASO 2: Recorrer las demás actividades
        for (int i = 1; i < actividades.size(); i++) {
            Actividad actual = actividades.get(i);
            
            // Si la actividad actual empieza después de que termine la última seleccionada
            if (actual.inicio >= ultimaSeleccionada.fin) {
                seleccionadas.add(actual);
                ultimaSeleccionada = actual;
            }
        }

        return seleccionadas;
    }

    public static void main(String[] args) {
        List<Actividad> lista = new ArrayList<>();
        lista.add(new Actividad("Tarea A", 10, 20));
        lista.add(new Actividad("Tarea B", 12, 25));
        lista.add(new Actividad("Tarea C", 20, 30));
        lista.add(new Actividad("Tarea D", 5, 9));
        lista.add(new Actividad("Tarea E", 1, 15));

        List<Actividad> resultado = seleccionarActividades(lista);

        System.out.println("Máximo número de actividades sin solapamiento:");
        for (Actividad a : resultado) {
            System.out.println("- " + a);
        }
    }
}