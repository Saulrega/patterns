package patterns.concurrency.eventbasedasynchronous;

import java.util.ArrayList;
import java.util.List;

public class AsyncEventSource {
    private final List<EventListener> listeners = new ArrayList<>();

    public void addListener(EventListener listener) {
        listeners.add(listener);
    }

    public void fireEvent(String message) {
        new Thread(() -> {
            Event event = new Event(message);
            for (EventListener listener : listeners) {
                listener.onEvent(event);
            }
        }).start();
    }
}
