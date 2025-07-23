package patterns.architectural.eventsourcing.events;

import patterns.architectural.eventsourcing.core.Event;

public class ProductoAgregadoEvent implements Event {
    public final String producto;
    public final int cantidad;

    public ProductoAgregadoEvent(String producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }
}
