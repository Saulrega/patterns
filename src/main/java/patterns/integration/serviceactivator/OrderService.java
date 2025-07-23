package patterns.integration.serviceactivator;

public class OrderService {
    public void processOrder(Order order) {
        System.out.println("Procesando pedido " + order.getId() + " de $" + order.getAmount());
    }
}
