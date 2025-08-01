package patterns.behavioral.visitor.vehicles;

public class Motorcycle implements Vehicle{

    private final int year;
    private final int kilometers;

    public Motorcycle(int year, int kilometers) {
        this.year = year;
        this.kilometers = kilometers;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visitMotorcycle(this);
    }

    public int getYear() {
        return year;
    }

    public int getKilometers() {
        return kilometers;
    }
}
