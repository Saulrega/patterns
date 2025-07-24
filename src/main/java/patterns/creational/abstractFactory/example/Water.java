package patterns.creational.abstractFactory.example;

public class Water implements Drink{

    @Override
    public void pour() {
        System.out.println("Pouring water");
    }
}
