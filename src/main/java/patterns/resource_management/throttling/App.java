package patterns.resource_management.throttling;

public class App {
    public static void main(String[] args) throws InterruptedException {
        Throttler throttler = new Throttler(5, 1000); // Máximo 5 requests por segundo

        for (int i = 0; i < 10; i++) {
            boolean allowed = throttler.allowRequest();
            if (allowed) {
                System.out.println("Request " + i + " PERMITIDO");
            } else {
                System.out.println("Request " + i + " RECHAZADO");
            }
            Thread.sleep(150); // Simula intervalo entre requests
        }
    }
}
