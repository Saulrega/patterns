package patterns.integration.logaggregation;

public class OrderService {
    private final LogAggregator aggregator;

    public OrderService(LogAggregator aggregator) {
        this.aggregator = aggregator;
    }

    public void createOrder(String orderId) {
        aggregator.log("[OrderService] Creando pedido " + orderId);
    }
}
