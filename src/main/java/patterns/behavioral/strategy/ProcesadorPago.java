package patterns.behavioral.strategy;

public class ProcesadorPago {
    private EstrategiaPago estrategia;

    public void setEstrategia(EstrategiaPago estrategia) {
        this.estrategia = estrategia;
    }

    public void procesarPago(double cantidad) {
        if (estrategia == null) {
            throw new IllegalStateException("❌ Estrategia de pago no definida");
        }
        estrategia.pagar(cantidad);
    }
}
