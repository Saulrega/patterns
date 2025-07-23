package patterns.concurrency.eventbasedasynchronous;

public class App {
    public static void main(String[] args) throws InterruptedException {
        AsyncEventSource source = new AsyncEventSource();

        source.addListener(event -> {
            System.out.println("Listener 1 recibió: " + event.getMessage() +
                    " (thread: " + Thread.currentThread().getName() + ")");
        });

        source.addListener(event -> {
            System.out.println("Listener 2 recibió: " + event.getMessage() +
                    " (thread: " + Thread.currentThread().getName() + ")");
        });

        System.out.println("Enviando evento...");
        source.fireEvent("Hola mundo!");

        Thread.sleep(1000); // Espera para ver salida
    }
}
