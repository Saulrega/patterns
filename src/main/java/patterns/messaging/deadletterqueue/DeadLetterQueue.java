package patterns.messaging.deadletterqueue;

import java.util.LinkedList;
import java.util.Queue;

public class DeadLetterQueue {
    private final Queue<Message> queue = new LinkedList<>();

    public void send(Message message) {
        queue.offer(message);
        System.out.println("Mensaje enviado a Dead Letter Queue: " + message.getContent());
    }

    public boolean hasMessages() {
        return !queue.isEmpty();
    }

    public Message receive() {
        return queue.poll();
    }
}
