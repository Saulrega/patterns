package patterns.creational.factory.transport;

public class Truck implements Transport {
    @Override
    public void deliver() {
        System.out.println("Entrega en camión por carretera.");
    }
}
