package patterns.messaging.scattergather;

import java.util.concurrent.Callable;

public class Worker implements Callable<String> {
    private final String name;
    private final int delayMs;

    public Worker(String name, int delayMs) {
        this.name = name;
        this.delayMs = delayMs;
    }

    @Override
    public String call() throws Exception {
        Thread.sleep(delayMs);
        return name + " respondió tras " + delayMs + "ms";
    }
}
