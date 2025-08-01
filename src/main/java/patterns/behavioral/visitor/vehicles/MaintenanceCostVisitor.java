package patterns.behavioral.visitor.vehicles;

public class MaintenanceCostVisitor implements Visitor{
    @Override
    public void visitCar(Car car) {
        double cost = (car.getKilometers() * .1) + (2025 - car.getYear()) * 50;
        System.out.println("Costo de mantenimiento para el automóvil: " + cost);
    }

    @Override
    public void visitMotorcycle(Motorcycle motorcycle) {
        double cost = motorcycle.getKilometers() * .05 + (2025 - motorcycle.getYear()) * 30;
        System.out.println("Costo de mantenimiento para la motocicleta: " + cost);
    }

    @Override
    public void visitTruck(Truck truck) {
        double cost = truck.getKilometers() * .15 + truck.getLoadCapacity() * 20 + (2025 - truck.getYear()) * 100;
        System.out.println("Costo de mantenimiento para el camión: " + cost);
    }
}
