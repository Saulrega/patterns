package patterns.resilience.retry;

public class App {
    public static void main(String[] args) {
        UnreliableService service = new UnreliableService();
        RetryPolicy retryPolicy = new RetryPolicy(5, 1000); // máximo 5 intentos, 1s entre cada uno

        try {
            String result = retryPolicy.execute(service);
            System.out.println("Resultado final: " + result);
        } catch (Exception e) {
            System.out.println("Error final: " + e.getMessage());
        }
    }
}
