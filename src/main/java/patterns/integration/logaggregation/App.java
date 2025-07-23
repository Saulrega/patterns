package patterns.integration.logaggregation;

public class App {
    public static void main(String[] args) {
        LogAggregator aggregator = new LogAggregator();
        OrderService orderService = new OrderService(aggregator);
        PaymentService paymentService = new PaymentService(aggregator);

        String orderId = "ORD-123";

        orderService.createOrder(orderId);
        paymentService.processPayment(orderId);

        aggregator.printLogs();
    }
}
