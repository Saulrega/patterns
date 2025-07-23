package patterns.behavioral.strategy;

public class PagoConPaypal implements EstrategiaPago {
    @Override
    public void pagar(double cantidad) {
        System.out.println("🅿️ Pagando $" + cantidad + " con PayPal.");
    }
}
