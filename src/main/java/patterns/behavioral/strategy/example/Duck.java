package patterns.behavioral.strategy.example;

public class Duck {

    private String name;
    private MovementStrategy strategy;

    public Duck(String name, MovementStrategy strategy) {
        this.name = name;
        this.strategy = strategy;

        System.out.println(this.name + " listo para competir\n");
    }

    public void performMove(){
        System.out.println(this.name + " se prepara para moverse... \n");
        this.strategy.move();
    }

    public void setStrategy(MovementStrategy strategy) {
        System.out.println(this.name + " cambio de estrategia.\n");
        this.strategy = strategy;
    }
}
