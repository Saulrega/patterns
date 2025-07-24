package patterns.creational.abstractFactory.vehicles;

public class GasCar implements Vehicle{
    @Override
    public void assemble() {
        System.out.println("Ensamblando un auto de combustión");
    }
}
