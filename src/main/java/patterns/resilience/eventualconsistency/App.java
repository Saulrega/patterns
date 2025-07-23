package patterns.resilience.eventualconsistency;

public class App {
    public static void main(String[] args) throws InterruptedException {
        InventoryService inventory = new InventoryService();
        OrderService orders = new OrderService(inventory);

        System.out.println("Stock inicial: " + inventory.getStock("producto1"));

        orders.placeOrder("producto1", 10);

        System.out.println("Stock después del pedido (antes de sincronizar): " + inventory.getStock("producto1"));

        Thread.sleep(5000); // Espera sincronización eventual

        System.out.println("Stock después de sincronizar: " + inventory.getStock("producto1"));
    }
}
