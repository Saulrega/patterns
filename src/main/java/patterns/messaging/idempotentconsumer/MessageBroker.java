package patterns.messaging.idempotentconsumer;

import java.util.LinkedList;
import java.util.Queue;

public class MessageBroker {
    private final Queue<OrderMessage> queue = new LinkedList<>();

    public void send(OrderMessage message) {
        queue.offer(message);
    }

    public OrderMessage receive() {
        return queue.poll();
    }

    public boolean hasMessages() {
        return !queue.isEmpty();
    }
}
