package patterns.architectural.soa.app;

import patterns.architectural.soa.core.*;
import patterns.architectural.soa.servicios.*;

public class App {
    public static void main(String[] args) {
        Bus bus = new Bus();

        bus.registrar(new ClienteService());
        bus.registrar(new PedidoService());

        System.out.println("\n🚀 Invocando servicios:");
        bus.invocar("clientes");
        bus.invocar("pedidos");
        bus.invocar("no-existe");
    }
}
