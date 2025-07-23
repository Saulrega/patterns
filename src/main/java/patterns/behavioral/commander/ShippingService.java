package patterns.behavioral.commander;

public class ShippingService {
    public void shipOrder(Order order) {
        System.out.println("📦 Enviando orden: " + order.getId());
        // Lógica de envío
    }
}

