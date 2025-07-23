package patterns.messaging.routingslip;

import java.util.LinkedList;
import java.util.Queue;

public class Message {
    private final String payload;
    private final Queue<String> routingSlip = new LinkedList<>();

    public Message(String payload) {
        this.payload = payload;
    }

    public String getPayload() {
        return payload;
    }

    public Queue<String> getRoutingSlip() {
        return routingSlip;
    }

    public void addStep(String step) {
        routingSlip.add(step);
    }

    public String nextStep() {
        return routingSlip.poll();
    }
}
