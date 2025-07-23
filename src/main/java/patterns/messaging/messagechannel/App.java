package patterns.messaging.messagechannel;

public class App {
    public static void main(String[] args) {
        MessageChannel<Order> orderChannel = new MessageChannel<>();
        MessageChannel<Notification> notificationChannel = new MessageChannel<>();

        // Productores
        orderChannel.send(new Order("ORD-001"));
        orderChannel.send(new Order("ORD-002"));
        notificationChannel.send(new Notification("Stock bajo en producto X"));
        notificationChannel.send(new Notification("Nuevo cliente registrado"));

        // Consumidores
        while (orderChannel.hasMessages()) {
            Order order = orderChannel.receive();
            System.out.println("Procesando pedido: " + order.getOrderId());
        }

        while (notificationChannel.hasMessages()) {
            Notification notif = notificationChannel.receive();
            System.out.println("Procesando notificación: " + notif.getMessage());
        }
    }
}
