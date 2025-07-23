package patterns.messaging.messagebroker;

public class Consumer {
    private final MessageBroker broker;

    public Consumer(MessageBroker broker) {
        this.broker = broker;
    }

    public void consume() {
        while (broker.hasMessages()) {
            Message msg = broker.receive();
            if (msg != null) {
                System.out.println("Consumer: Procesando mensaje -> " + msg.getPayload());
            }
        }
    }
}
