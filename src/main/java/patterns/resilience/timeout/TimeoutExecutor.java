package patterns.resilience.timeout;

import java.util.concurrent.*;

public class TimeoutExecutor {
    private final ExecutorService executor = Executors.newCachedThreadPool();

    public String callWithTimeout(Callable<String> task, long timeoutMillis) throws Exception {
        Future<String> future = executor.submit(task);
        try {
            return future.get(timeoutMillis, TimeUnit.MILLISECONDS);
        } catch (TimeoutException e) {
            future.cancel(true);
            throw new TimeoutException("Tiempo de espera excedido");
        }
    }

    public void shutdown() {
        executor.shutdown();
    }
}
