package patterns.resilience.queuebasedloadleveling;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class WorkQueue {
    private final BlockingQueue<String> queue = new LinkedBlockingQueue<>();

    public void enqueue(String work) throws InterruptedException {
        queue.put(work);
        System.out.println("Trabajo encolado: " + work);
    }

    public void startWorker() {
        Thread worker = new Thread(() -> {
            while (true) {
                try {
                    String work = queue.take();
                    System.out.println("Procesando: " + work);
                    Thread.sleep(1000); // Simula procesamiento lento
                } catch (InterruptedException e) {
                    break;
                }
            }
        });
        worker.start();
    }
}
