package patterns.structural.decorator.example;

public class SMSDecorator extends NotificationDecorator {

    public SMSDecorator(Notification notification) {
        super(notification);
    }

    private void sendEmail(String message){
        System.out.println("Enviando notificación por SMS: " + message);
    }

    @Override
    public void send(String message){
        super.send(message);
        this.sendEmail(message);
    }
}
