package patterns.behavioral.strategy.example;

public class WalkClumsily implements MovementStrategy {

    @Override
    public void move() {
        System.out.println("El pato camina torpemente por la orilla");
    }
}
