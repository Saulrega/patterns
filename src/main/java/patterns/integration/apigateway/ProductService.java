package patterns.integration.apigateway;

public class ProductService {
    public String getProduct(String productId) {
        return "Producto: " + productId + " (Zapatos)";
    }
}
