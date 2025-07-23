package patterns.concurrency.actormodel;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.function.Consumer;

public class Actor<T> {
    private final BlockingQueue<T> mailbox = new LinkedBlockingQueue<>();
    private final Thread worker;

    public Actor(Consumer<T> handler) {
        worker = new Thread(() -> {
            try {
                while (true) {
                    T message = mailbox.take();
                    handler.accept(message);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        worker.start();
    }

    public void tell(T message) {
        mailbox.offer(message);
    }

    public void shutdown() {
        worker.interrupt();
    }
}
