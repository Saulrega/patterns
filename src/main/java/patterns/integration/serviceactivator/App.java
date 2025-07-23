package patterns.integration.serviceactivator;

public class App {
    public static void main(String[] args) {
        MessageQueue queue = new MessageQueue();
        OrderService orderService = new OrderService();
        OrderServiceActivator activator = new OrderServiceActivator(queue, orderService);

        // Simula envío de mensajes
        queue.send(new Order("ORD-001", 150.0));
        queue.send(new Order("ORD-002", 300.0));

        // Activador procesa mensajes
        activator.pollAndProcess();
    }
}
