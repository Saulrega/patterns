package patterns.resilience.circuitbreaker;

public class App {
    public static void main(String[] args) throws InterruptedException {
        UnreliableService service = new UnreliableService();
        CircuitBreaker breaker = new CircuitBreaker(3, 3000); // trip después de 3 fallas, reintento tras 3s

        for (int i = 0; i < 20; i++) {
            try {
                String response = breaker.call(service);
                System.out.println("Respuesta: " + response);
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

            Thread.sleep(500);
        }
    }
}
