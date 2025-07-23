package patterns.behavioral.commander;

public class Commander {
    private final PaymentService paymentService;
    private final ShippingService shippingService;
    private final MessagingService messagingService;

    public Commander(PaymentService paymentService, ShippingService shippingService, MessagingService messagingService) {
        this.paymentService = paymentService;
        this.shippingService = shippingService;
        this.messagingService = messagingService;
    }

    public void placeOrder(Order order) {
        try {
            paymentService.processPayment(order);
            shippingService.shipOrder(order);
            messagingService.sendConfirmation(order);
            System.out.println("✅ Orden procesada exitosamente.");
        } catch (Exception e) {
            System.out.println("❌ Error al procesar la orden: " + e.getMessage());
            // Aquí se podrían implementar acciones compensatorias para revertir operaciones anteriores
        }
    }
}
