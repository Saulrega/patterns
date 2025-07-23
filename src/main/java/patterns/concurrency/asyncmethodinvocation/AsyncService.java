package patterns.concurrency.asyncmethodinvocation;

import java.util.concurrent.*;

public class AsyncService {
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    public Future<Integer> computeAsync(int input) {
        return executor.submit(() -> {
            System.out.println("Ejecutando tarea pesada en thread: " + Thread.currentThread().getName());
            Thread.sleep(1000); // Simula cálculo pesado
            return input * 10;
        });
    }

    public void shutdown() {
        executor.shutdown();
    }
}
