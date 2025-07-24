package patterns.creational.abstractFactory.vehicles;

public class GasEngine implements Engine{
    @Override
    public void start() {
        System.out.println("Arrancando motor de combustión");
    }
}
