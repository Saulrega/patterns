package patterns.messaging.routingslip;

public interface Processor {
    void process(Message message, RoutingSlip router);
}
