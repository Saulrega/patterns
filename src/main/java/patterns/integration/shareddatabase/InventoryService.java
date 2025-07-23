package patterns.integration.shareddatabase;

public class InventoryService {
    private final SharedDatabase db;

    public InventoryService(SharedDatabase db) {
        this.db = db;
    }

    public void restock(String product, int quantity) {
        int current = db.getStock(product);
        db.updateStock(product, current + quantity);
        System.out.println("InventoryService -> " + product + " nuevo stock: " + db.getStock(product));
    }
}
