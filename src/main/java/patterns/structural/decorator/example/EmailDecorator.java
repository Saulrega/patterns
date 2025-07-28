package patterns.structural.decorator.example;

public class EmailDecorator extends NotificationDecorator{

    public EmailDecorator(Notification notification) {
        super(notification);
    }

    private void sendEmail(String message){
        System.out.println("Enviando notificación por correo electrónico: " + message);
    }

    @Override
    public void send(String message){
        super.send(message);
        this.sendEmail(message);
    }
}
