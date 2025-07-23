package patterns.messaging.scattergather;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class ScatterGather {
    private final ExecutorService executor = Executors.newFixedThreadPool(3);

    public List<String> scatterAndGather(List<Worker> tasks) throws InterruptedException {
        List<Future<String>> futures = executor.invokeAll(tasks);
        List<String> results = new ArrayList<>();
        for (Future<String> f : futures) {
            try {
                results.add(f.get());
            } catch (ExecutionException e) {
                results.add("Error: " + e.getMessage());
            }
        }
        return results;
    }

    public void shutdown() {
        executor.shutdown();
    }
}
