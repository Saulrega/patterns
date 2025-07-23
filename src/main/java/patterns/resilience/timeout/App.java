package patterns.resilience.timeout;

public class App {
    public static void main(String[] args) {
        SlowService service = new SlowService();
        TimeoutExecutor timeoutExecutor = new TimeoutExecutor();

        try {
            String response = timeoutExecutor.callWithTimeout(() -> service.call(), 2000);
            System.out.println("Respuesta: " + response);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            timeoutExecutor.shutdown();
        }
    }
}
