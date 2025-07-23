package patterns.creational.singleton;

public class App {
    public static void main(String[] args) {
        Logger logger1 = Logger.getInstance();
        logger1.log("Primera llamada");

        Logger logger2 = Logger.getInstance();
        logger2.log("Segunda llamada");

        System.out.println("¿logger1 y logger2 son el mismo? " + (logger1 == logger2));
    }
}
