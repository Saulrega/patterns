package patterns.concurrency.producerconsumer;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class App {
    public static void main(String[] args) {
        BlockingQueue<String> queue = new LinkedBlockingQueue<>(5);

        // Productor
        Thread producer = new Thread(() -> {
            int counter = 0;
            try {
                while (true) {
                    String msg = "Mensaje " + counter++;
                    queue.put(msg);
                    System.out.println("Productor produjo: " + msg);
                    Thread.sleep(200);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Consumidor
        Thread consumer = new Thread(() -> {
            try {
                while (true) {
                    String msg = queue.take();
                    System.out.println("Consumidor procesó: " + msg);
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
