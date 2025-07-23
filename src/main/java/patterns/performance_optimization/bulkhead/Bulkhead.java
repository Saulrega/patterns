package patterns.performance_optimization.bulkhead;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Bulkhead {
    private final ExecutorService servicePool;
    private final ExecutorService reportingPool;

    public Bulkhead(int serviceThreads, int reportingThreads) {
        servicePool = Executors.newFixedThreadPool(serviceThreads);
        reportingPool = Executors.newFixedThreadPool(reportingThreads);
    }

    public void submitServiceTask(Runnable task) {
        servicePool.submit(task);
    }

    public void submitReportingTask(Runnable task) {
        reportingPool.submit(task);
    }

    public void shutdown() {
        servicePool.shutdown();
        reportingPool.shutdown();
    }
}
