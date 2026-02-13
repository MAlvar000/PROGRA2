package EJERCICIOS.Ejercicio1;
import java.time.Instant;
import java.time.Duration;
import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static class LecturaSensor {
        private final String id;
        private final double valor;
        private final String tipo;
        private final Instant timestamp;

        public LecturaSensor(String id, double valor, String tipo, Instant timestamp) {
            this.id = id;
            this.valor = valor;
            this.tipo = tipo;
            this.timestamp = timestamp;
        }

        public String getId() { return id; }
        public double getValor() { return valor; }
        public String getTipo() { return tipo; }
        public Instant getTimestamp() { return timestamp; }

        @Override
        public String toString() {
            return "LecturaSensor{id='%s', valor=%s, tipo='%s', timestamp=%s}"
                    .formatted(id, valor, tipo, timestamp);
        }
    }

    public static List<LecturaSensor> filtrarPorTipo(List<LecturaSensor> lecturas, String tipo) {
        return lecturas.stream()
                .filter(l -> l.getTipo().equalsIgnoreCase(tipo))
                .collect(Collectors.toList());
    }

    public static OptionalDouble promedioUltimas24h(List<LecturaSensor> lecturas) {
        Instant limite = Instant.now().minus(Duration.ofHours(24));

        return lecturas.stream()
                .filter(l -> !l.getTimestamp().isBefore(limite)) // timestamp >= limite
                .mapToDouble(LecturaSensor::getValor)
                .average();
    }

    public static Optional<LecturaSensor> lecturaMaxima(List<LecturaSensor> lecturas) {
        return lecturas.stream()
                .max(Comparator.comparingDouble(LecturaSensor::getValor));
    }

    public static void main(String[] args) {
        List<LecturaSensor> lecturas = List.of(
                new LecturaSensor("S1", 22.5, "TEMP", Instant.now().minus(Duration.ofHours(2))),
                new LecturaSensor("S2", 60.1, "HUM",  Instant.now().minus(Duration.ofHours(1))),
                new LecturaSensor("S3", 25.9, "TEMP", Instant.now().minus(Duration.ofHours(30))), // fuera 24h
                new LecturaSensor("S4", 80.0, "HUM",  Instant.now().minus(Duration.ofMinutes(10))),
                new LecturaSensor("S5", 19.0, "TEMP", Instant.now().minus(Duration.ofHours(5)))
        );
        List<LecturaSensor> temp = filtrarPorTipo(lecturas, "TEMP");
        System.out.println("TEMP -> " + temp);

        OptionalDouble avg24 = promedioUltimas24h(lecturas);
        System.out.println("Promedio últimas 24h -> " + (avg24.isPresent() ? avg24.getAsDouble() : "sin datos"));

        Optional<LecturaSensor> max = lecturaMaxima(lecturas);
        System.out.println("Lectura máxima -> " + max.orElse(null));
    }
}