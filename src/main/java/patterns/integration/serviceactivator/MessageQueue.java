package patterns.integration.serviceactivator;

import java.util.LinkedList;
import java.util.Queue;

public class MessageQueue {
    private final Queue<Order> queue = new LinkedList<>();

    public void send(Order order) {
        queue.offer(order);
    }

    public Order receive() {
        return queue.poll();
    }

    public boolean hasMessages() {
        return !queue.isEmpty();
    }
}
