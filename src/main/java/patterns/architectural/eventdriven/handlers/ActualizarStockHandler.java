package patterns.architectural.eventdriven.handlers;

import patterns.architectural.eventdriven.core.EventHandler;
import patterns.architectural.eventdriven.events.PedidoCreadoEvent;

public class ActualizarStockHandler implements EventHandler<PedidoCreadoEvent> {
    @Override
    public void handle(PedidoCreadoEvent event) {
        System.out.println("📦 Actualizando stock para: " + event.getPedido().getProducto());
    }
}
