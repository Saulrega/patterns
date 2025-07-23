package patterns.messaging.idempotentconsumer;

public class App {
    public static void main(String[] args) {
        MessageBroker broker = new MessageBroker();
        IdempotentConsumer consumer = new IdempotentConsumer();

        // Simula mensajes, incluyendo duplicados
        broker.send(new OrderMessage("ORD-001", "Pedido de zapatos"));
        broker.send(new OrderMessage("ORD-001", "Pedido de zapatos (duplicado)"));
        broker.send(new OrderMessage("ORD-002", "Pedido de remera"));

        while (broker.hasMessages()) {
            OrderMessage msg = broker.receive();
            consumer.consume(msg);
        }
    }
}
