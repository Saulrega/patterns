package patterns.testing.servicestub;

public class PaymentServiceStub implements PaymentService {
    @Override
    public boolean charge(String creditCardNumber, double amount) {
        // Simula respuesta exitosa
        return true;
    }
}
