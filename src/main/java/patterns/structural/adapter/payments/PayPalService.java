package patterns.structural.adapter.payments;

public class PayPalService {

    void sendPayment(int amount){
        System.out.println("Procesando pago de $" + amount + " con Paypal");
    }
}
