package patterns.messaging.pubsub;

public class App {
    public static void main(String[] args) {
        EventBus bus = new EventBus();

        // Suscriptor 1
        bus.subscribe(msg -> System.out.println("Logger recibió: " + msg));

        // Suscriptor 2
        bus.subscribe(msg -> {
            if (msg.contains("ALERTA")) {
                System.out.println("Monitor de ALERTAS -> Acción tomada");
            }
        });

        // Publicar eventos
        bus.publish("Sistema iniciado");
        bus.publish("ALERTA: CPU al 95%");
    }
}
