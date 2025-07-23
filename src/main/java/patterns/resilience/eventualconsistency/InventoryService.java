package patterns.resilience.eventualconsistency;

import java.util.HashMap;
import java.util.Map;

public class InventoryService {
    private final Map<String, Integer> stock = new HashMap<>();

    public InventoryService() {
        stock.put("producto1", 100);
    }

    public void receiveStockReductionEvent(String productId, int quantity) {
        new Thread(() -> {
            try {
                Thread.sleep(3000); // Simula sincronización eventual
            } catch (InterruptedException ignored) {}
            int current = stock.getOrDefault(productId, 0);
            stock.put(productId, current - quantity);
            System.out.println("Stock actualizado para " + productId + ": " + stock.get(productId));
        }).start();
    }

    public int getStock(String productId) {
        return stock.getOrDefault(productId, 0);
    }
}
