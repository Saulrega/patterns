package patterns.concurrency.eventqueue;

public class App {
    public static void main(String[] args) {
        EventQueue eventQueue = new EventQueue();

        // Consumidor
        Thread consumer = new Thread(() -> {
            try {
                while (true) {
                    Event event = eventQueue.take();
                    System.out.println("Procesando evento: " + event.getData() +
                            " (thread: " + Thread.currentThread().getName() + ")");
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        consumer.start();

        // Productor
        new Thread(() -> {
            int counter = 0;
            try {
                while (true) {
                    Event event = new Event("Evento " + counter++);
                    eventQueue.publish(event);
                    System.out.println("Publicado: " + event.getData());
                    Thread.sleep(200);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }).start();
    }
}
