package patterns.integration.anticorruption;

public class Order {
    private final String id;
    private final String itemName;
    private final double amount;
    private final boolean active;

    public Order(String id, String itemName, double amount, boolean active) {
        this.id = id;
        this.itemName = itemName;
        this.amount = amount;
        this.active = active;
    }

    public String getId() {
        return id;
    }

    public String getItemName() {
        return itemName;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isActive() {
        return active;
    }
}
