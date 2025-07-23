package patterns.behavioral.strategy;

public class PagoConCriptomoneda implements EstrategiaPago {
    @Override
    public void pagar(double cantidad) {
        System.out.println("₿ Pagando $" + cantidad + " en criptomonedas.");
    }
}

