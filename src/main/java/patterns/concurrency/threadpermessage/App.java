package patterns.concurrency.threadpermessage;

public class App {
    public static void main(String[] args) throws InterruptedException {
        MessageHandler handler = new MessageHandler();

        for (int i = 0; i < 5; i++) {
            handler.handle("Mensaje " + i);
            Thread.sleep(200); // Simula llegada de mensajes escalonada
        }
    }
}
