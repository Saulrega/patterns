package patterns.messaging.envelopewrapper;

public class App {
    public static void main(String[] args) {
        Order order = new Order("ORD-456", 200.0);
        Envelope<Order> envelope = new Envelope<>(order);
        envelope.addHeader("CorrelationId", "12345");
        envelope.addHeader("Timestamp", System.currentTimeMillis());
        envelope.addHeader("Priority", "High");

        MessageHandler handler = new MessageHandler();
        handler.handle(envelope);
    }
}
