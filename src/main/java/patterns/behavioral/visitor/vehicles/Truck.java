package patterns.behavioral.visitor.vehicles;

public class Truck implements Vehicle{

    private final int year;
    private final int kilometers;
    private final int loadCapacity;

    public Truck(int year, int kilometers, int loadCapacity) {
        this.year = year;
        this.kilometers = kilometers;
        this.loadCapacity = loadCapacity;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visitTruck(this);
    }

    public int getYear() {
        return year;
    }

    public int getKilometers() {
        return kilometers;
    }

    public int getLoadCapacity() {
        return loadCapacity;
    }
}
