package patterns.concurrency.threadpermessage;

public class MessageHandler {
    public void handle(String message) {
        new Thread(() -> {
            System.out.println(Thread.currentThread().getName() + " procesando mensaje: " + message);
            try {
                Thread.sleep(1000); // Simula procesamiento
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println(Thread.currentThread().getName() + " completó mensaje: " + message);
        }).start();
    }
}
