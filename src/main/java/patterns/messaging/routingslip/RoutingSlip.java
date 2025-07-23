package patterns.messaging.routingslip;

import java.util.HashMap;
import java.util.Map;

public class RoutingSlip {
    private final Map<String, Processor> registry = new HashMap<>();

    public void register(String step, Processor processor) {
        registry.put(step, processor);
    }

    public void route(Message message) {
        String next = message.nextStep();
        if (next != null) {
            Processor processor = registry.get(next);
            if (processor != null) {
                processor.process(message, this);
            } else {
                System.out.println("No hay processor para: " + next);
            }
        } else {
            System.out.println("Routing Slip completado para mensaje: " + message.getPayload());
        }
    }
}
