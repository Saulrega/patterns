package patterns.creational.abstractFactory.vehicles;

public class ElectricCar implements Vehicle{
    @Override
    public void assemble() {
        System.out.println("Ensamblando un auto eléctrico");
    }
}
