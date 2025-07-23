package patterns.resilience.retry;

public class RetryPolicy {
    private final int maxAttempts;
    private final long delayMillis;

    public RetryPolicy(int maxAttempts, long delayMillis) {
        this.maxAttempts = maxAttempts;
        this.delayMillis = delayMillis;
    }

    public String execute(UnreliableService service) {
        int attempts = 0;

        while (true) {
            try {
                attempts++;
                return service.call();
            } catch (Exception e) {
                if (attempts >= maxAttempts) {
                    throw new RuntimeException("Máximos intentos alcanzados", e);
                }
                System.out.println("Intento " + attempts + " falló: " + e.getMessage() + ". Reintentando...");
                try {
                    Thread.sleep(delayMillis);
                } catch (InterruptedException ignored) {}
            }
        }
    }
}
