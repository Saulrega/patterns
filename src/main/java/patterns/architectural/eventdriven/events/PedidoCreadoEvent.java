package patterns.architectural.eventdriven.events;

import patterns.architectural.eventdriven.core.Event;
import patterns.architectural.eventdriven.model.Pedido;

public class PedidoCreadoEvent implements Event {
    private final Pedido pedido;

    public PedidoCreadoEvent(Pedido pedido) {
        this.pedido = pedido;
    }

    public Pedido getPedido() {
        return pedido;
    }
}
