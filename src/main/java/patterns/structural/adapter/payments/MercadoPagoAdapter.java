package patterns.structural.adapter.payments;

public class MercadoPagoAdapter implements PaymentProcessor {

    private final MercadoPagoService service = new MercadoPagoService();

    @Override
    public void processPayment(int amount) {
        service.pay(amount);
    }
}
