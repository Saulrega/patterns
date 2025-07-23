package patterns.messaging.envelopewrapper;

public class MessageHandler {
    public void handle(Envelope<Order> envelope) {
        System.out.println("Procesando orden: " + envelope.getPayload().getOrderId());
        System.out.println("Monto: " + envelope.getPayload().getAmount());
        System.out.println("Headers:");
        envelope.getHeaders().forEach((k, v) -> System.out.println(k + " : " + v));
    }
}
