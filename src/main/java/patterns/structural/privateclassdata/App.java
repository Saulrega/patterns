package patterns.structural.privateclassdata;

public class App {
    public static void main(String[] args) {
        Engine motor = new Engine(150, "Fiat", 1.6);
        motor.start();
        motor.stop();
    }
}
