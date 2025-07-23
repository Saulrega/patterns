package patterns.architectural.eventsourcing.core;

import java.util.*;

public class EventStore {
    private final Map<String, List<Event>> store = new HashMap<>();

    public void append(String id, Event event) {
        store.computeIfAbsent(id, k -> new ArrayList<>()).add(event);
    }

    public List<Event> getEvents(String id) {
        return store.getOrDefault(id, Collections.emptyList());
    }
}
