package patterns.structural.adapter.payments;

public class StripeService {

    public void makeCharge(int amount){
        System.out.println("Procesando pago de $" + amount + " con Stripe");
    }
}
