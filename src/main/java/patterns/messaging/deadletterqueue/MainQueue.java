package patterns.messaging.deadletterqueue;

import java.util.LinkedList;
import java.util.Queue;

public class MainQueue {
    private final Queue<Message> queue = new LinkedList<>();

    public void send(Message message) {
        queue.offer(message);
    }

    public Message receive() {
        return queue.poll();
    }

    public boolean hasMessages() {
        return !queue.isEmpty();
    }
}
