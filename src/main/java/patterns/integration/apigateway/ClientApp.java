package patterns.integration.apigateway;

public class ClientApp {
    public static void main(String[] args) {
        ProductService ps = new ProductService();
        OrderService os = new OrderService();
        ApiGateway gateway = new ApiGateway(ps, os);

        // Simula solicitudes de cliente
        gateway.handleRequest("/product", "123");
        gateway.handleRequest("/order", "123");
        gateway.handleRequest("/unknown", "test");
    }
}
