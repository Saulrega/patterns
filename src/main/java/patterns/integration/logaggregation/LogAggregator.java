package patterns.integration.logaggregation;

import java.util.ArrayList;
import java.util.List;

public class LogAggregator {
    private final List<String> logs = new ArrayList<>();

    public void log(String message) {
        logs.add(message);
    }

    public void printLogs() {
        System.out.println("\n=== LOG AGGREGATOR OUTPUT ===");
        logs.forEach(System.out::println);
    }
}
