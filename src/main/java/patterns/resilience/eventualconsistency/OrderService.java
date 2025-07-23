package patterns.resilience.eventualconsistency;

public class OrderService {
    private final InventoryService inventoryService;

    public OrderService(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    public void placeOrder(String productId, int quantity) {
        System.out.println("Pedido realizado: " + productId + " x" + quantity);
        // Asumimos éxito local inmediato
        // Notificamos al inventario
        inventoryService.receiveStockReductionEvent(productId, quantity);
    }
}
