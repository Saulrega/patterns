package patterns.architectural.eventdriven.core;

import java.util.*;

public class EventBus {
    private final Map<Class<? extends Event>, List<EventHandler<? extends Event>>> listeners = new HashMap<>();

    public <T extends Event> void register(Class<T> eventType, EventHandler<T> handler) {
        listeners.computeIfAbsent(eventType, k -> new ArrayList<>()).add(handler);
    }

    @SuppressWarnings("unchecked")
    public <T extends Event> void emit(T event) {
        List<EventHandler<? extends Event>> handlers = listeners.get(event.getClass());
        if (handlers != null) {
            handlers.forEach(handler -> ((EventHandler<T>) handler).handle(event));
        }
    }
}
