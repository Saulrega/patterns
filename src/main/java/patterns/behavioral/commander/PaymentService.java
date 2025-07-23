package patterns.behavioral.commander;

public class PaymentService {
    public void processPayment(Order order) {
        System.out.println("💳 Procesando pago para la orden: " + order.getId());
        // Lógica de procesamiento de pago
    }
}

