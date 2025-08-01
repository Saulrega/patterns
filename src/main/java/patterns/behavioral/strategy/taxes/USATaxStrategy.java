package patterns.behavioral.strategy.taxes;

public class USATaxStrategy implements TaxStrategy{

    @Override
    public double calculateTax(int amount) {
        return amount * .1;
    }

}
