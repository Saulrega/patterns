package patterns.messaging.messagebroker;

public class App {
    public static void main(String[] args) {
        MessageBroker broker = new MessageBroker();
        Producer producer = new Producer(broker);
        Consumer consumer = new Consumer(broker);

        producer.produce("Mensaje 1");
        producer.produce("Mensaje 2");
        producer.produce("Mensaje 3");

        consumer.consume();
    }
}
