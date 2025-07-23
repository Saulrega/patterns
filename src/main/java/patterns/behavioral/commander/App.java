package patterns.behavioral.commander;

public class App {
    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService();
        ShippingService shippingService = new ShippingService();
        MessagingService messagingService = new MessagingService();

        Commander commander = new Commander(paymentService, shippingService, messagingService);

        Order order = new Order("ORD123", "Libro", 29.99);
        commander.placeOrder(order);
    }
}

