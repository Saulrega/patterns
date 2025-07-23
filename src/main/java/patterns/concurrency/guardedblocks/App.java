package patterns.concurrency.guardedblocks;

public class App {
    public static void main(String[] args) {
        GuardedBuffer<String> buffer = new GuardedBuffer<>(5);

        Thread producer = new Thread(() -> {
            int counter = 0;
            try {
                while (true) {
                    String message = "Mensaje " + counter++;
                    buffer.put(message);
                    System.out.println("Productor produjo: " + message);
                    Thread.sleep(200);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                while (true) {
                    String message = buffer.take();
                    System.out.println("Consumidor consumió: " + message);
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
    }
}
