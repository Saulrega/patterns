package patterns.behavioral.strategy.taxes;

public class CanadaTaxStrategy implements TaxStrategy{
    @Override
    public double calculateTax(int amount) {
        return amount * .13;
    }
}
