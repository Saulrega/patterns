package patterns.messaging.messagebroker;

public class Producer {
    private final MessageBroker broker;

    public Producer(MessageBroker broker) {
        this.broker = broker;
    }

    public void produce(String payload) {
        broker.send(new Message(payload));
    }
}
