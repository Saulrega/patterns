package patterns.behavioral.fluent;

public class App {
    public static void main(String[] args) {
        new Pizza()
                .conMasa("Delgada")
                .conSalsa("Tomate")
                .conQueso("Mozzarella")
                .conTopping("Pepperoni")
                .hornear();
    }
}

