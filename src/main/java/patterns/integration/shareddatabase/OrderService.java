package patterns.integration.shareddatabase;

public class OrderService {
    private final SharedDatabase db;

    public OrderService(SharedDatabase db) {
        this.db = db;
    }

    public void placeOrder(String product, int quantity) {
        int current = db.getStock(product);
        if (current >= quantity) {
            db.updateStock(product, current - quantity);
            System.out.println("OrderService -> Pedido confirmado de " + quantity + " " + product);
        } else {
            System.out.println("OrderService -> Stock insuficiente de " + product);
        }
    }
}
