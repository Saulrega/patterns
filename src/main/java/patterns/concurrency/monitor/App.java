package patterns.concurrency.monitor;

public class App {
    public static void main(String[] args) {
        MessageQueueMonitor queue = new MessageQueueMonitor(3);

        // Productor
        Thread producer = new Thread(() -> {
            int counter = 0;
            try {
                while (true) {
                    queue.put("Mensaje " + counter++);
                    Thread.sleep(200);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Productor");

        // Consumidor
        Thread consumer = new Thread(() -> {
            try {
                while (true) {
                    queue.take();
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Consumidor");

        producer.start();
        consumer.start();
    }
}
