package patterns.messaging.eventaggregator;

public interface EventListener {
    void handle(Object event);
}
