package patterns.architectural.eventdriven.handlers;

import patterns.architectural.eventdriven.core.EventHandler;
import patterns.architectural.eventdriven.events.PedidoCreadoEvent;

public class NotificarClienteHandler implements EventHandler<PedidoCreadoEvent> {
    @Override
    public void handle(PedidoCreadoEvent event) {
        System.out.println("📧 Notificando al cliente por pedido: " + event.getPedido().getId());
    }
}
