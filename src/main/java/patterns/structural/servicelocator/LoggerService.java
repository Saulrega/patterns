package patterns.structural.servicelocator;

public class LoggerService implements Service {
    @Override
    public void execute() {
        System.out.println("Ejecutando servicio de log");
    }

    @Override
    public String getName() {
        return "LoggerService";
    }
}
