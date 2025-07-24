package patterns.creational.abstractFactory.vehicles;

public class GasVehicleFactory implements VehicleFactory{
    @Override
    public Vehicle createVehicle() {
        return new GasCar();
    }

    @Override
    public Engine createEngine() {
        return new GasEngine();
    }
}
