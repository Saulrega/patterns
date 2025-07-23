package patterns.architectural.seda.core;

public class Evento {
    private final Pedido pedido;

    public Evento(Pedido pedido) {
        this.pedido = pedido;
    }

    public Pedido getPedido() {
        return pedido;
    }
}
