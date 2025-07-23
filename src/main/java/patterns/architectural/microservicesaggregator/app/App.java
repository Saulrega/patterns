package patterns.architectural.microservicesaggregator.app;

import patterns.architectural.microservicesaggregator.aggregator.AggregatorService;
import patterns.architectural.microservicesaggregator.services.*;

public class App {
    public static void main(String[] args) {
        var usuarioService = new UsuarioService();
        var ordenService = new OrdenService();
        var aggregator = new AggregatorService(usuarioService, ordenService);

        System.out.println("🔗 Datos agregados del usuario 1:");
        System.out.println(aggregator.obtenerUsuarioConOrdenes("1"));
    }
}
