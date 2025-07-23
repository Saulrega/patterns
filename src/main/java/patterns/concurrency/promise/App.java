package patterns.concurrency.promise;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class App {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        System.out.println("Iniciando tarea asincrónica...");

        CompletableFuture<Integer> promise = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
            return 42;
        });

        promise
                .thenApply(result -> result * 2)
                .thenAccept(result -> System.out.println("Resultado procesado: " + result));

        System.out.println("Haciendo otras cosas mientras tanto...");
        Thread.sleep(3000);

    }
}
