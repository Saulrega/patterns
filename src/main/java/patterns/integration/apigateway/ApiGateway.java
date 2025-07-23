package patterns.integration.apigateway;

public class ApiGateway {
    private final ProductService productService;
    private final OrderService orderService;

    public ApiGateway(ProductService ps, OrderService os) {
        this.productService = ps;
        this.orderService = os;
    }

    public void handleRequest(String path, String param) {
        if (path.equals("/product")) {
            String response = productService.getProduct(param);
            System.out.println("API Gateway -> Respuesta: " + response);
        } else if (path.equals("/order")) {
            String response = orderService.placeOrder(param, 2);
            System.out.println("API Gateway -> Respuesta: " + response);
        } else {
            System.out.println("API Gateway -> Ruta no encontrada");
        }
    }
}
