package patterns.architectural.eventsourcing.app;

import patterns.architectural.eventsourcing.core.*;
import patterns.architectural.eventsourcing.events.*;
import patterns.architectural.eventsourcing.model.Carrito;

public class App {
    public static void main(String[] args) {
        String carritoId = "abc123";
        EventStore store = new EventStore();

        // --- Crear nuevo carrito y generar eventos ---
        Carrito carrito = new Carrito(carritoId);
        carrito.agregarProducto("Auriculares", 2);
        carrito.agregarProducto("Mouse", 1);

        // --- Guardar eventos en el Event Store ---
        for (Event event : carrito.getUncommittedEvents()) {
            store.append(carritoId, event);
        }
        carrito.clearUncommittedEvents();

        System.out.println("\n🎬 Carrito original:");
        carrito.mostrarContenido();

        carrito.removerProducto("Auriculares");
        for (Event event : carrito.getUncommittedEvents()) {
            store.append(carritoId, event);
        }

        // --- Reconstruir carrito desde eventos ---
        Carrito reconstruido = new Carrito(carritoId);
        for (Event event : store.getEvents(carritoId)) {
            reconstruido.apply(event);
        }

        System.out.println("\n🧩 Carrito reconstruido:");
        reconstruido.mostrarContenido();
    }
}
