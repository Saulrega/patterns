package patterns.creational.factory.transport;

public class Ship implements Transport {
    @Override
    public void deliver() {
        System.out.println("Entrega en barco por mar.");
    }
}
