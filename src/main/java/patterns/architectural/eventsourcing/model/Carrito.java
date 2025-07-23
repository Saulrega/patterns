package patterns.architectural.eventsourcing.model;

import patterns.architectural.eventsourcing.core.*;
import patterns.architectural.eventsourcing.events.*;

import java.util.*;

public class Carrito extends EventSourcedAggregate {
    private final String id;
    private final Map<String, Integer> productos = new HashMap<>();
    private final List<Event> uncommittedEvents = new ArrayList<>();

    public Carrito(String id) {
        this.id = id;
    }

    public void agregarProducto(String producto, int cantidad) {
        ProductoAgregadoEvent event = new ProductoAgregadoEvent(producto, cantidad);
        apply(event);
        uncommittedEvents.add(event);
    }

    public void removerProducto(String producto) {
        ProductoRemovidoEvent event = new ProductoRemovidoEvent(producto);
        apply(event);
        uncommittedEvents.add(event);
    }

    @Override
    public void apply(Event event) {
        if (event instanceof ProductoAgregadoEvent e) {
            productos.put(e.producto, productos.getOrDefault(e.producto, 0) + e.cantidad);
        } else if (event instanceof ProductoRemovidoEvent e) {
            productos.remove(e.producto);
        }
    }

    public void mostrarContenido() {
        System.out.println("🛒 Carrito [" + id + "]:");
        productos.forEach((k, v) -> System.out.println("- " + k + " x" + v));
    }

    @Override
    public List<Event> getUncommittedEvents() {
        return uncommittedEvents;
    }

    @Override
    public void clearUncommittedEvents() {
        uncommittedEvents.clear();
    }
}
