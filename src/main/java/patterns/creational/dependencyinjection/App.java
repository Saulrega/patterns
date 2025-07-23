package patterns.creational.dependencyinjection;

import patterns.creational.dependencyinjection.notification.EmailService;
import patterns.creational.dependencyinjection.notification.MessageService;
import patterns.creational.dependencyinjection.notification.Notifier;
import patterns.creational.dependencyinjection.notification.SMSService;

public class App {
    public static void main(String[] args) {
        // Acá decidimos qué implementación inyectar
        MessageService emailService = new EmailService();
        Notifier emailNotifier = new Notifier(emailService);
        emailNotifier.notify("¡Hola desde el patrón DI!", "dev@correo.com");

        MessageService smsService = new SMSService();
        Notifier smsNotifier = new Notifier(smsService);
        smsNotifier.notify("Te llegó un mensaje", "+5491112345678");
    }
}
