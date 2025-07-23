package patterns.structural.servicelocator;

public class EmailService implements Service {
    @Override
    public void execute() {
        System.out.println("Enviando email desde EmailService");
    }

    @Override
    public String getName() {
        return "EmailService";
    }
}
