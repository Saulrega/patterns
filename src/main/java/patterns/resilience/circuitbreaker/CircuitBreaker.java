package patterns.resilience.circuitbreaker;

public class CircuitBreaker {
    enum State { CLOSED, OPEN, HALF_OPEN }

    private final int failureThreshold;
    private final long retryTimePeriod; // en ms
    private int failureCount = 0;
    private long lastFailureTime = 0;
    private State state = State.CLOSED;

    public CircuitBreaker(int failureThreshold, long retryTimePeriod) {
        this.failureThreshold = failureThreshold;
        this.retryTimePeriod = retryTimePeriod;
    }

    public String call(UnreliableService service) {
        long currentTime = System.currentTimeMillis();

        switch (state) {
            case OPEN:
                if (currentTime - lastFailureTime > retryTimePeriod) {
                    state = State.HALF_OPEN;
                } else {
                    throw new RuntimeException("Circuito abierto - llamada bloqueada");
                }
                break;
            case HALF_OPEN:
                // intentamos solo una vez
                try {
                    String response = service.call();
                    reset();
                    return response;
                } catch (Exception e) {
                    trip();
                    throw e;
                }
            case CLOSED:
                try {
                    String response = service.call();
                    reset();
                    return response;
                } catch (Exception e) {
                    failureCount++;
                    if (failureCount >= failureThreshold) {
                        trip();
                    }
                    throw e;
                }
        }
        throw new IllegalStateException("Estado desconocido");
    }

    private void reset() {
        state = State.CLOSED;
        failureCount = 0;
    }

    private void trip() {
        state = State.OPEN;
        lastFailureTime = System.currentTimeMillis();
        System.out.println("Circuit breaker abierto");
    }
}
