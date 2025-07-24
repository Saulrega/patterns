package patterns.creational.abstractFactory.vehicles;

public class ElectricEngine implements Engine{
    @Override
    public void start() {
        System.out.println("Arrancando motor eléctrico");
    }
}
