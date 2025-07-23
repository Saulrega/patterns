package patterns.integration.shareddatabase;

public class App {
    public static void main(String[] args) {
        SharedDatabase db = new SharedDatabase();

        InventoryService inventory = new InventoryService(db);
        OrderService order = new OrderService(db);

        inventory.restock("Zapatos", 10);
        order.placeOrder("Zapatos", 5);
        order.placeOrder("Zapatos", 6);
    }
}
