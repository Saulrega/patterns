package patterns.resource_management.throttling;

public class Throttler {
    private final int maxRequests;
    private final long intervalMillis;
    private int requestCount = 0;
    private long windowStart = System.currentTimeMillis();

    public Throttler(int maxRequests, long intervalMillis) {
        this.maxRequests = maxRequests;
        this.intervalMillis = intervalMillis;
    }

    public synchronized boolean allowRequest() {
        long now = System.currentTimeMillis();
        if (now - windowStart >= intervalMillis) {
            // Reset ventana
            requestCount = 0;
            windowStart = now;
        }

        if (requestCount < maxRequests) {
            requestCount++;
            return true;
        }

        return false;
    }
}
