package patterns.behavioral.commander;

public class MessagingService {
    public void sendConfirmation(Order order) {
        System.out.println("✉️ Enviando confirmación para la orden: " + order.getId());
        // Lógica de envío de confirmación
    }
}

