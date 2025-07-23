package patterns.structural.sessionfacade;

public class App {
    public static void main(String[] args) {
        OrderFacade facade = new OrderFacade();

        facade.placeOrder(1, "Laptop", 2);
    }
}
