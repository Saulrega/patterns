package patterns.resilience.saga;

public class OrderService {
    public void createOrder() {
        System.out.println("Pedido creado");
    }

    public void cancelOrder() {
        System.out.println("Pedido cancelado");
    }
}
