package patterns.messaging.messagedispatcher;

public interface MessageHandler<T extends Message> {
    void handle(T message);
}
