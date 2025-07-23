package patterns.concurrency.completablefuture;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class App {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        System.out.println("Iniciando proceso asincrónico...");

        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000); // Simula trabajo pesado
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
            return 42;
        });

        future
                .thenApply(result -> result * 2)
                .thenAccept(result -> System.out.println("Resultado procesado: " + result))
                .exceptionally(ex -> {
                    System.out.println("Ocurrió un error: " + ex.getMessage());
                    return null;
                });

        System.out.println("Haciendo otras cosas mientras tanto...");

        // Esperamos para ver la salida antes de terminar el programa
        Thread.sleep(2000);
    }
}
