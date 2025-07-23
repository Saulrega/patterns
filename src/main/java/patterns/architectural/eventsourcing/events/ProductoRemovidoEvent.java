package patterns.architectural.eventsourcing.events;

import patterns.architectural.eventsourcing.core.Event;

public class ProductoRemovidoEvent implements Event {
    public final String producto;

    public ProductoRemovidoEvent(String producto) {
        this.producto = producto;
    }
}
