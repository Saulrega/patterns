package patterns.architectural.eventsourcing.core;

import java.util.List;

public abstract class EventSourcedAggregate {
    public abstract void apply(Event event);
    public abstract List<Event> getUncommittedEvents();
    public abstract void clearUncommittedEvents();
}
