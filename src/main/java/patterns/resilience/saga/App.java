package patterns.resilience.saga;

public class App {
    public static void main(String[] args) {
        OrderService orderService = new OrderService();
        InventoryService inventoryService = new InventoryService();
        PaymentService paymentService = new PaymentService();

        SagaOrchestrator saga = new SagaOrchestrator(orderService, inventoryService, paymentService);
        saga.execute();
    }
}
