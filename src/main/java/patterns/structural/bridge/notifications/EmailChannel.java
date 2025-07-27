package patterns.structural.bridge.notifications;

public class EmailChannel implements NotificationChannel {

    @Override
    public void sendMessage(String message) {
        System.out.println("Enviando correo electrónico: " + message);
    }
}
