package patterns.integration.serviceactivator;

public class OrderServiceActivator {
    private final MessageQueue queue;
    private final OrderService service;

    public OrderServiceActivator(MessageQueue queue, OrderService service) {
        this.queue = queue;
        this.service = service;
    }

    public void pollAndProcess() {
        while (queue.hasMessages()) {
            Order order = queue.receive();
            service.processOrder(order);
        }
    }
}
