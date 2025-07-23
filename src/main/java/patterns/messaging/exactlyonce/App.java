package patterns.messaging.exactlyonce;

public class App {
    public static void main(String[] args) {
        MessageBroker broker = new MessageBroker();
        ExactlyOnceConsumer consumer = new ExactlyOnceConsumer();

        // Simula envío con duplicados
        broker.send(new Message("msg-001", "Evento 1"));
        broker.send(new Message("msg-001", "Evento 1 (duplicado)"));
        broker.send(new Message("msg-002", "Evento 2"));

        while (broker.hasMessages()) {
            Message msg = broker.receive();
            consumer.process(msg);
        }
    }
}
