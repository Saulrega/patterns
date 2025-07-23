package patterns.messaging.scattergather;

import java.util.Arrays;
import java.util.List;

public class App {
    public static void main(String[] args) throws InterruptedException {
        ScatterGather scatterGather = new ScatterGather();

        List<Worker> workers = Arrays.asList(
                new Worker("Servicio A", 500),
                new Worker("Servicio B", 1000),
                new Worker("Servicio C", 700)
        );

        System.out.println("Iniciando Scatter-Gather...");
        List<String> results = scatterGather.scatterAndGather(workers);
        System.out.println("\nResultados recolectados:");
        results.forEach(System.out::println);

        scatterGather.shutdown();
    }
}
