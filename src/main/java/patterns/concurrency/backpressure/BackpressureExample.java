package patterns.concurrency.backpressure;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class BackpressureExample {
    public static void main(String[] args) throws InterruptedException {
        int queueCapacity = 5;
        BlockingQueue<String> queue = new LinkedBlockingQueue<>(queueCapacity);

        Thread producer = new Thread(() -> {
            int counter = 0;
            try {
                while (true) {
                    String message = "Mensaje " + counter++;
                    queue.put(message); // bloquea si la cola está llena
                    System.out.println("Productor: produjo -> " + message);
                    Thread.sleep(100); // produce rápido
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                while (true) {
                    String message = queue.take();
                    System.out.println("Consumidor: procesando -> " + message);
                    Thread.sleep(500); // procesa lento
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();

        Thread.sleep(5000);
        producer.interrupt();
        consumer.interrupt();
    }
}
