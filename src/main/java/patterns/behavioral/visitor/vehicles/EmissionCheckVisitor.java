package patterns.behavioral.visitor.vehicles;

public class EmissionCheckVisitor implements Visitor{
    @Override
    public void visitCar(Car car) {
        boolean passes = car.getYear() > 2000 && car.getKilometers() < 200_000;
        System.out.println("Automóvil cumple con emisiones: " + (passes ? "Sí" : "No"));
    }

    @Override
    public void visitMotorcycle(Motorcycle motorcycle) {
        boolean passes = motorcycle.getYear() > 2005 && motorcycle.getKilometers() < 100_000;
        System.out.println("Automóvil cumple con emisiones: " + (passes ? "Sí" : "No"));
    }

    @Override
    public void visitTruck(Truck truck) {
        boolean passes = truck.getYear() > 2010 && truck.getKilometers() < 300_000;
        System.out.println("Automóvil cumple con emisiones: " + (passes ? "Sí" : "No"));
    }
}
