import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class Filtrado {

    static class Sensor {
        String id, tipo;
        double valor;
        Instant timestamp;

        Sensor(String id, double valor, String tipo, Instant timestamp) {
            this.id = id;
            this.tipo = tipo;
            this.valor = valor;
            this.timestamp = timestamp;
        }

        @Override
        public String toString() {
            return id + " " + tipo + " " + valor + " " + timestamp;
        }
    }

    public static void main(String[] args) {

        List<Sensor> lecturas = List.of(
                new Sensor("S1", 10.5, "TEMP", Instant.now().minus(2, ChronoUnit.HOURS)),
                new Sensor("S2", 20.0, "TEMP", Instant.now().minus(26, ChronoUnit.HOURS)),
                new Sensor("S3", 50.0, "HUM",  Instant.now().minus(1, ChronoUnit.HOURS))
        );

        var temp = lecturas.stream().filter(l -> l.tipo.equals("TEMP")).toList();

        double avg = lecturas.stream()
                .filter(l -> l.timestamp.isAfter(Instant.now().minus(24, ChronoUnit.HOURS)))
                .mapToDouble(l -> l.valor)
                .average().orElse(0);

        var max = lecturas.stream()
                .max(Comparator.comparingDouble(l -> l.valor))
                .orElse(null);

        System.out.println("TEMP: " + temp);
        System.out.println("Avg 24h: " + avg);
        System.out.println("Max: " + max);
    }
}
