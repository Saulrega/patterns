package patterns.messaging.routingslip;

public class App {
    public static void main(String[] args) {
        RoutingSlip routingSlip = new RoutingSlip();

        // Procesadores de ejemplo
        routingSlip.register("validar", (msg, router) -> {
            System.out.println("Validando: " + msg.getPayload());
            router.route(msg);
        });

        routingSlip.register("transformar", (msg, router) -> {
            System.out.println("Transformando: " + msg.getPayload());
            router.route(msg);
        });

        routingSlip.register("guardar", (msg, router) -> {
            System.out.println("Guardando: " + msg.getPayload());
            router.route(msg);
        });

        // Crea mensaje con pasos dinámicos
        Message msg = new Message("Pedido #123");
        msg.addStep("validar");
        msg.addStep("transformar");
        msg.addStep("guardar");

        // Inicia flujo
        routingSlip.route(msg);
    }
}
