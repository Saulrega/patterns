package patterns.creational.registry;

public class SMSService implements Service {
    @Override
    public void execute() {
        System.out.println("Ejecutando SMSService");
    }
}
