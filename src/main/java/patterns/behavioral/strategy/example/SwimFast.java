package patterns.behavioral.strategy.example;

public class SwimFast implements MovementStrategy{

    @Override
    public void move() {
        System.out.println("El pato nada rápidamente sobre el aguaa");
    }
}
