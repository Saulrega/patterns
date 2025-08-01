package patterns.behavioral.strategy.taxes;

public class GermanyTaxStrategy implements TaxStrategy{
    @Override
    public double calculateTax(int amount) {
        return amount * .19;
    }
}
