package patterns.structural.adapter.payments;

public class MercadoPagoService {

    public void pay(int amount){
        System.out.println("Procesando pago de $" + amount + " con MercadoPago");
    }
}
