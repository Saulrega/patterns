package patterns.behavioral.healthcheck;

import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        HealthCheckAggregator monitor = new HealthCheckAggregator(Arrays.asList(
                new ServicioBaseDeDatos(),
                new ServicioAPI()
        ));

        monitor.verificarSalud();
    }
}

