package patterns.messaging.databus;

public interface DataBusSubscriber {
    void handle(Object event);
}
