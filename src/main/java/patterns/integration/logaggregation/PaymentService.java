package patterns.integration.logaggregation;

public class PaymentService {
    private final LogAggregator aggregator;

    public PaymentService(LogAggregator aggregator) {
        this.aggregator = aggregator;
    }

    public void processPayment(String orderId) {
        aggregator.log("[PaymentService] Procesando pago para " + orderId);
    }
}
