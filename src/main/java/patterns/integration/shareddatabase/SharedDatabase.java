package patterns.integration.shareddatabase;

import java.util.HashMap;
import java.util.Map;

public class SharedDatabase {
    private final Map<String, Integer> productStock = new HashMap<>();

    public void addProduct(String product, int quantity) {
        productStock.put(product, quantity);
    }

    public int getStock(String product) {
        return productStock.getOrDefault(product, 0);
    }

    public void updateStock(String product, int quantity) {
        productStock.put(product, quantity);
    }

    public Map<String, Integer> getAllProducts() {
        return productStock;
    }
}
