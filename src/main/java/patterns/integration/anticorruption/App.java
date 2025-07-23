package patterns.integration.anticorruption;

public class App {
    public static void main(String[] args) {
        ExternalOrderService external = new ExternalOrderService();
        OrderTranslator translator = new OrderTranslator();
        OrderService orderService = new OrderService(external, translator);

        Order internalOrder = orderService.getOrder("EXT-001");
        System.out.println("Pedido interno -> ID: " + internalOrder.getId() +
                ", Item: " + internalOrder.getItemName() +
                ", Monto: " + internalOrder.getAmount() +
                ", Activo: " + internalOrder.isActive());
    }
}
