package patterns.resilience.retry;

import java.util.Random;

public class UnreliableService {
    private final Random random = new Random();

    public String call() {
        if (random.nextInt(3) == 0) { // 33% de éxito
            return "Respuesta exitosa!";
        } else {
            throw new RuntimeException("Falla de red simulada");
        }
    }
}
