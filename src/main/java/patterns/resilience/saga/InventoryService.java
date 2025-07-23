package patterns.resilience.saga;

public class InventoryService {
    public void reduceStock() {
        System.out.println("Stock reducido");
    }

    public void compensateStock() {
        System.out.println("Stock restituido");
    }
}
