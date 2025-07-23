package patterns.messaging.messagebroker;

import java.util.LinkedList;
import java.util.Queue;

public class MessageBroker {
    private final Queue<Message> queue = new LinkedList<>();

    public void send(Message message) {
        System.out.println("Broker: Recibido mensaje -> " + message.getPayload());
        queue.offer(message);
    }

    public Message receive() {
        return queue.poll();
    }

    public boolean hasMessages() {
        return !queue.isEmpty();
    }
}
