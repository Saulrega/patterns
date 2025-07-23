package patterns.concurrency.future;

import java.util.concurrent.*;

public class App {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        System.out.println("Enviando tarea al futuro...");

        Future<Integer> future = executor.submit(() -> {
            Thread.sleep(1000); // Simula cálculo pesado
            return 42;
        });

        System.out.println("Haciendo otras cosas mientras la tarea se procesa...");

        // Bloquea hasta que el resultado esté listo
        Integer result = future.get();
        System.out.println("Resultado de la tarea: " + result);

        executor.shutdown();
    }
}
