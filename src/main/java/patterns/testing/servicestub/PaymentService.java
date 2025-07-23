package patterns.testing.servicestub;

public interface PaymentService {
    boolean charge(String creditCardNumber, double amount);
}
