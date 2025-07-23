package patterns.messaging.competingconsumers;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class MessageQueue {
    private final BlockingQueue<Message> queue = new LinkedBlockingQueue<>();

    public void send(Message message) {
        queue.offer(message);
    }

    public Message receive() throws InterruptedException {
        return queue.take();
    }
}
