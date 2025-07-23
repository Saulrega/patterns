package patterns.structural.markerinterface;

public class Invoice {
    private final double amount;

    public Invoice(double amount) {
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }
}
