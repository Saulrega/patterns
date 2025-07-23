package patterns.concurrency.asyncmethodinvocation;

import java.util.concurrent.Future;

public class App {
    public static void main(String[] args) throws Exception {
        AsyncService service = new AsyncService();

        System.out.println("Invocando computeAsync...");
        Future<Integer> future = service.computeAsync(5);

        System.out.println("Haciendo otras cosas mientras se calcula...");

        // Bloqueamos esperando el resultado (en un escenario real podrías hacer polling, o callback)
        Integer result = future.get();
        System.out.println("Resultado: " + result);

        service.shutdown();
    }
}
