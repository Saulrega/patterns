package patterns.resilience.fallback;

import java.util.Random;

public class RemoteService {
    private final Random random = new Random();

    public String fetchData() {
        if (random.nextBoolean()) {
            throw new RuntimeException("Servicio externo no disponible");
        }
        return "Datos del servicio remoto";
    }
}
