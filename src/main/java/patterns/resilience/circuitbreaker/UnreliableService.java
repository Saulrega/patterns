package patterns.resilience.circuitbreaker;

import java.util.Random;

public class UnreliableService {
    private final Random random = new Random();

    public String call() {
        if (random.nextInt(4) == 0) { // 25% chance de éxito
            return "Respuesta exitosa!";
        } else {
            throw new RuntimeException("Falla en el servicio");
        }
    }
}
