package patterns.creational.abstractFactory.vehicles;

public class ElectricVehicleFactory implements VehicleFactory{
    @Override
    public Vehicle createVehicle() {
        return new ElectricCar();
    }

    @Override
    public Engine createEngine() {
        return new ElectricEngine();
    }
}
