package patterns.structural.sessionfacade;

public class OrderFacade {
    private final OrderDAO dao = new OrderDAO();
    private final InventoryService inventory = new InventoryService();

    public void placeOrder(int orderId, String product, int quantity) {
        System.out.println("Procesando pedido...");

        if (inventory.checkStock(product, quantity)) {
            Order order = new Order(orderId, product, quantity);
            dao.save(order);
            System.out.println("Pedido realizado con éxito!");
        } else {
            System.out.println("Stock insuficiente. Pedido cancelado.");
        }
    }
}
