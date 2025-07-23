package patterns.resilience.idempotency;

import java.util.HashMap;
import java.util.Map;

public class OrderService {
    private final Map<String, String> processedRequests = new HashMap<>();

    public String createOrder(String idempotencyKey) {
        if (processedRequests.containsKey(idempotencyKey)) {
            System.out.println("Request repetido detectado. Devolviendo resultado anterior.");
            return processedRequests.get(idempotencyKey);
        }

        String orderId = "ORD-" + System.currentTimeMillis();
        processedRequests.put(idempotencyKey, orderId);
        System.out.println("Orden creada: " + orderId);
        return orderId;
    }
}
