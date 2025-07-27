package patterns.structural.adapter.payments;

public class StripeAdapter implements PaymentProcessor{

    private final StripeService service = new StripeService();

    @Override
    public void processPayment(int amount) {
        service.makeCharge(amount);
    }
}
