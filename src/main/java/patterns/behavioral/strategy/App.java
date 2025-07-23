package patterns.behavioral.strategy;

public class App {
    public static void main(String[] args) {
        ProcesadorPago procesador = new ProcesadorPago();

        procesador.setEstrategia(new PagoConTarjeta());
        procesador.procesarPago(100.0);

        procesador.setEstrategia(new PagoConPaypal());
        procesador.procesarPago(75.5);

        procesador.setEstrategia(new PagoConCriptomoneda());
        procesador.procesarPago(0.02);
    }
}

