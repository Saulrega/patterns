package patterns.creational.abstractFactory.vehicles;

public interface VehicleFactory {
    Vehicle createVehicle();
    Engine createEngine();
}
