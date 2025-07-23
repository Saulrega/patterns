package patterns.structural.servicelocator;

public class App {
    public static void main(String[] args) {
        // Registrar servicios
        ServiceLocator.registerService(new LoggerService());
        ServiceLocator.registerService(new EmailService());

        // Obtener y usar servicios
        Service logService = ServiceLocator.getService("LoggerService");
        logService.execute();

        Service emailService = ServiceLocator.getService("EmailService");
        emailService.execute();
    }
}
