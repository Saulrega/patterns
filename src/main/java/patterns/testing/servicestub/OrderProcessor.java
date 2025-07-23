package patterns.testing.servicestub;

public class OrderProcessor {
    private final PaymentService paymentService;

    public OrderProcessor(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public boolean processOrder(String creditCardNumber, double amount) {
        return paymentService.charge(creditCardNumber, amount);
    }
}
