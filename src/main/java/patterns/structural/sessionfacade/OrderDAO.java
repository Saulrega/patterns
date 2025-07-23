package patterns.structural.sessionfacade;

public class OrderDAO {
    public void save(Order order) {
        System.out.println("Guardando pedido en DB: " + order.getId());
    }
}
