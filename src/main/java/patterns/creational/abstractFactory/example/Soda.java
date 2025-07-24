package patterns.creational.abstractFactory.example;

public class Soda implements Drink {

    @Override
    public void pour() {
        System.out.println("Pouring soda");
    }
}
