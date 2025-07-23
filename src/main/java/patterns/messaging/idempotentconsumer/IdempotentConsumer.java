package patterns.messaging.idempotentconsumer;

import java.util.HashSet;
import java.util.Set;

public class IdempotentConsumer {
    private final Set<String> processedOrderIds = new HashSet<>();

    public void consume(OrderMessage message) {
        if (processedOrderIds.contains(message.getOrderId())) {
            System.out.println("Mensaje duplicado detectado, ignorando -> " + message.getOrderId());
            return;
        }

        System.out.println("Procesando nuevo pedido: " + message.getOrderId() + " -> " + message.getContent());
        processedOrderIds.add(message.getOrderId());
    }
}
