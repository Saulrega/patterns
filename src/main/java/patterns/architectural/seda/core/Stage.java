package patterns.architectural.seda.core;

import java.util.concurrent.*;
import java.util.function.Consumer;

public class Stage {
    private final BlockingQueue<Evento> queue = new LinkedBlockingQueue<>();
    private final ExecutorService pool;

    public Stage(String nombre, int threads, Consumer<Evento> handler) {
        this.pool = Executors.newFixedThreadPool(threads);
        Runnable worker = () -> {
            while (true) {
                try {
                    Evento evento = queue.take();
                    handler.accept(evento);
                } catch (InterruptedException ignored) {}
            }
        };
        for (int i = 0; i < threads; i++) {
            pool.submit(worker);
        }
    }

    public void enviar(Evento evento) {
        queue.offer(evento);
    }
}
