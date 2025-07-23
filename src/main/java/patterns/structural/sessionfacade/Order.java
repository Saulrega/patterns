package patterns.structural.sessionfacade;

public class Order {
    private final int id;
    private final String product;
    private final int quantity;

    public Order(int id, String product, int quantity) {
        this.id = id;
        this.product = product;
        this.quantity = quantity;
    }

    public int getId() { return id; }
    public String getProduct() { return product; }
    public int getQuantity() { return quantity; }
}
