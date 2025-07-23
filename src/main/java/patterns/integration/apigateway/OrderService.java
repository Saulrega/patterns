package patterns.integration.apigateway;

public class OrderService {
    public String placeOrder(String productId, int quantity) {
        return "Pedido realizado de " + quantity + " unidades de producto " + productId;
    }
}
