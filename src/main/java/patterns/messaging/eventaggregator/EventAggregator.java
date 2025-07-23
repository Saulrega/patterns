package patterns.messaging.eventaggregator;

import java.util.ArrayList;
import java.util.List;

public class EventAggregator {
    private final List<EventListener> listeners = new ArrayList<>();

    public void subscribe(EventListener listener) {
        listeners.add(listener);
    }

    public void publish(Object event) {
        for (EventListener listener : listeners) {
            listener.handle(event);
        }
    }
}
