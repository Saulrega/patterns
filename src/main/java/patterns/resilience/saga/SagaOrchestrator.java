package patterns.resilience.saga;

public class SagaOrchestrator {
    private final OrderService orderService;
    private final InventoryService inventoryService;
    private final PaymentService paymentService;

    public SagaOrchestrator(OrderService o, InventoryService i, PaymentService p) {
        this.orderService = o;
        this.inventoryService = i;
        this.paymentService = p;
    }

    public void execute() {
        try {
            orderService.createOrder();
            inventoryService.reduceStock();
            paymentService.charge();
            System.out.println("Saga completada con éxito");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            inventoryService.compensateStock();
            orderService.cancelOrder();
            System.out.println("Saga revertida");
        }
    }
}
