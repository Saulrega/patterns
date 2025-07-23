package patterns.messaging.pubsub;

public interface Subscriber {
    void handle(String message);
}
