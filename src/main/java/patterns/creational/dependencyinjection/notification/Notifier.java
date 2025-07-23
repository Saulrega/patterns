package patterns.creational.dependencyinjection.notification;

public class Notifier {
    private final MessageService messageService;

    public Notifier(MessageService service) {
        this.messageService = service;
    }

    public void notify(String message, String to) {
        messageService.sendMessage(message, to);
    }
}
