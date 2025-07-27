package patterns.structural.adapter.payments;

public class PayPalAdapter implements PaymentProcessor{

    private final PayPalService service = new PayPalService();

    @Override
    public void processPayment(int amount) {
        service.sendPayment(amount);
    }
}
