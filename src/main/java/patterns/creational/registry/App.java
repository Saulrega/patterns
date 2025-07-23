package patterns.creational.registry;

public class App {
    public static void main(String[] args) {
        ServiceRegistry.register("email", new EmailService());
        ServiceRegistry.register("sms", new SMSService());

        Service email = ServiceRegistry.get("email");
        email.execute();

        Service sms = ServiceRegistry.get("sms");
        sms.execute();
    }
}
