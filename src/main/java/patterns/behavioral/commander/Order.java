package patterns.behavioral.commander;

public class Order {
    private final String id;
    private final String product;
    private final double amount;

    public Order(String id, String product, double amount) {
        this.id = id;
        this.product = product;
        this.amount = amount;
    }

    public String getId() {
        return id;
    }

    // Otros getters y lógica relacionada
}

