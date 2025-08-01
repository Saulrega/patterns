package patterns.behavioral.strategy.example;

public class FlyOverWater implements MovementStrategy {

    @Override
    public void move() {
        System.out.println("El pato vuela elegantemente sobre el aguaa");
    }
}
