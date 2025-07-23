package patterns.messaging.databus;

import java.util.ArrayList;
import java.util.List;

public class DataBus {
    private final List<DataBusSubscriber> subscribers = new ArrayList<>();

    public void subscribe(DataBusSubscriber subscriber) {
        subscribers.add(subscriber);
    }

    public void publish(Object event) {
        for (DataBusSubscriber subscriber : subscribers) {
            subscriber.handle(event);
        }
    }
}
