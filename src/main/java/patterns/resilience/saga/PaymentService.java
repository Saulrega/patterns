package patterns.resilience.saga;

import java.util.Random;

public class PaymentService {
    private final Random random = new Random();

    public void charge() {
        if (random.nextBoolean()) {
            throw new RuntimeException("Fallo en cobro");
        }
        System.out.println("Cobro exitoso");
    }
}
