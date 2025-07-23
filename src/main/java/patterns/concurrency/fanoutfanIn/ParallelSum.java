package patterns.concurrency.fanoutfanIn;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class ParallelSum {
    public static long sumRange(long start, long end) {
        long sum = 0;
        for (long i = start; i <= end; i++) {
            sum += i;
        }
        return sum;
    }

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        ExecutorService executor = Executors.newFixedThreadPool(4);
        List<Future<Long>> futures = new ArrayList<>();

        long range = 1_000_000;
        long chunkSize = range / 4;

        // Fan-Out: lanzamos 4 tareas en paralelo
        for (int i = 0; i < 4; i++) {
            long start = i * chunkSize + 1;
            long end = (i + 1) * chunkSize;
            futures.add(executor.submit(() -> {
                long partial = sumRange(start, end);
                System.out.println("Suma parcial de " + start + " a " + end + ": " + partial);
                return partial;
            }));
        }

        // Fan-In: combinamos los resultados
        long totalSum = 0;
        for (Future<Long> f : futures) {
            totalSum += f.get();
        }

        System.out.println("Suma total: " + totalSum);

        executor.shutdown();
    }
}
