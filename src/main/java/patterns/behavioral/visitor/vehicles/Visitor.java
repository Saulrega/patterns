package patterns.behavioral.visitor.vehicles;

public interface Visitor {
    void visitCar(Car car);
    void visitMotorcycle(Motorcycle motorcycle);
    void visitTruck(Truck truck);
}
