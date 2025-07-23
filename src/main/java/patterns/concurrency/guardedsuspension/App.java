package patterns.concurrency.guardedsuspension;

public class App {
    public static void main(String[] args) {
        GuardedBuffer<String> buffer = new GuardedBuffer<>(3);

        // Consumidor
        Thread consumer = new Thread(() -> {
            try {
                while (true) {
                    String item = buffer.take();
                    System.out.println("Consumidor tomó: " + item);
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Productor
        Thread producer = new Thread(() -> {
            int counter = 0;
            try {
                while (true) {
                    String item = "Mensaje " + counter++;
                    buffer.put(item);
                    System.out.println("Productor puso: " + item);
                    Thread.sleep(200);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
    }
}
