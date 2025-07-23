package patterns.concurrency.halfsynchHalfasync;

import java.util.concurrent.*;

public class HalfSyncHalfAsyncServer {
    private final BlockingQueue<Task> queue = new LinkedBlockingQueue<>();
    private final ExecutorService workers = Executors.newFixedThreadPool(4);

    public void start() {
        // Dispatcher: loop asíncrono
        Thread dispatcher = new Thread(() -> {
            int counter = 0;
            try {
                while (true) {
                    Task task = new Task("Mensaje " + counter++);
                    queue.put(task);
                    System.out.println("[Async Layer] Recibido: " + task.getData());
                    Thread.sleep(200); // simula llegada de solicitudes
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        dispatcher.start();

        // Capa síncrona: workers que procesan tareas
        for (int i = 0; i < 4; i++) {
            workers.submit(() -> {
                try {
                    while (true) {
                        Task task = queue.take();
                        System.out.println("[Sync Layer] Procesando: " + task.getData() +
                                " (thread: " + Thread.currentThread().getName() + ")");
                        Thread.sleep(500); // simula procesamiento
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
    }

    public void shutdown() {
        workers.shutdownNow();
    }
}
