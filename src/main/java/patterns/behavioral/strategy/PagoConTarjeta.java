package patterns.behavioral.strategy;

public class PagoConTarjeta implements EstrategiaPago {
    @Override
    public void pagar(double cantidad) {
        System.out.println("💳 Pagando $" + cantidad + " con tarjeta de crédito.");
    }
}

