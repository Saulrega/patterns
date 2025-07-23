package patterns.concurrency.masterworker;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class MasterWorkerExample {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        ExecutorService workers = Executors.newFixedThreadPool(4);
        List<Future<Long>> futures = new ArrayList<>();

        long totalRange = 1_000_000;
        long chunkSize = totalRange / 4;

        // Master: divide el trabajo
        for (int i = 0; i < 4; i++) {
            long start = i * chunkSize + 1;
            long end = (i + 1) * chunkSize;

            Callable<Long> task = () -> {
                long sum = 0;
                for (long j = start; j <= end; j++) {
                    sum += j;
                }
                System.out.println(Thread.currentThread().getName() + " sumó rango: " + start + " - " + end + " = " + sum);
                return sum;
            };

            futures.add(workers.submit(task));
        }

        // Master: combina resultados
        long totalSum = 0;
        for (Future<Long> f : futures) {
            totalSum += f.get();
        }

        System.out.println("Suma total: " + totalSum);

        workers.shutdown();
    }
}
