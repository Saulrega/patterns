package patterns.behavioral.strategy.taxes;

public class TaxCalculator {

    private TaxStrategy strategy;

    public TaxCalculator(TaxStrategy strategy) {
        this.strategy = strategy;
    }

    public double calculate(int amount) {
        return this.strategy.calculateTax(amount);
    }

    public void setStrategy(TaxStrategy strategy) {
        this.strategy = strategy;
    }
}
