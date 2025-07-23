package patterns.concurrency.activeobject;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class ActiveObject {
    private final BlockingQueue<Runnable> taskQueue = new LinkedBlockingQueue<>();
    private final Thread worker;

    public ActiveObject() {
        worker = new Thread(() -> {
            while (true) {
                try {
                    Runnable task = taskQueue.take();
                    task.run();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        });
        worker.start();
    }

    public void doSomething(String message) {
        taskQueue.offer(() -> {
            System.out.println("Procesando: " + message + " en thread " + Thread.currentThread().getName());
            try {
                Thread.sleep(500); // simula trabajo
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
    }

    public void shutdown() {
        worker.interrupt();
    }
}
