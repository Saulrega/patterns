package patterns.messaging.messagechannel;

import java.util.LinkedList;
import java.util.Queue;

public class MessageChannel<T> {
    private final Queue<T> queue = new LinkedList<>();

    public void send(T message) {
        queue.offer(message);
    }

    public T receive() {
        return queue.poll();
    }

    public boolean hasMessages() {
        return !queue.isEmpty();
    }
}
