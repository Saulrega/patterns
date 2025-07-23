package patterns.creational.registry;

public class EmailService implements Service {
    @Override
    public void execute() {
        System.out.println("Ejecutando EmailService");
    }
}
