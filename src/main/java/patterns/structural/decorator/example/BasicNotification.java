package patterns.structural.decorator.example;

public class BasicNotification implements Notification {

    @Override
    public void send(String message) {
        System.out.println("Enviando notificacion básica: " + message);
    }
}
