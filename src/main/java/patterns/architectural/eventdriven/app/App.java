package patterns.architectural.eventdriven.app;

import patterns.architectural.eventdriven.core.EventBus;
import patterns.architectural.eventdriven.events.PedidoCreadoEvent;
import patterns.architectural.eventdriven.handlers.NotificarClienteHandler;
import patterns.architectural.eventdriven.handlers.ActualizarStockHandler;
import patterns.architectural.eventdriven.model.Pedido;

public class App {
    public static void main(String[] args) {
        EventBus bus = new EventBus();

        // Registro de handlers
        bus.register(PedidoCreadoEvent.class, new NotificarClienteHandler());
        bus.register(PedidoCreadoEvent.class, new ActualizarStockHandler());

        // Crear pedido
        Pedido pedido = new Pedido("123", "Laptop", 1);
        System.out.println("🚀 Pedido creado: " + pedido);

        // Emitir evento
        bus.emit(new PedidoCreadoEvent(pedido));
    }
}
