package patterns.resilience.idempotency;

public class App {
    public static void main(String[] args) throws InterruptedException {
        OrderService orderService = new OrderService();

        String key = "abc-123";

        String order1 = orderService.createOrder(key);
        System.out.println("Primera respuesta: " + order1);

        Thread.sleep(1000); // Simula retraso o retry

        String order2 = orderService.createOrder(key);
        System.out.println("Segunda respuesta (retry): " + order2);
    }
}
