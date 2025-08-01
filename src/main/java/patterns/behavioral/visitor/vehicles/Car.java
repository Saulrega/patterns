package patterns.behavioral.visitor.vehicles;

public class Car implements Vehicle{

    private final int year;
    private final int kilometers;

    public Car(int year, int kilometers) {
        this.year = year;
        this.kilometers = kilometers;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visitCar(this);
    }

    public int getYear() {
        return year;
    }

    public int getKilometers() {
        return kilometers;
    }
}
