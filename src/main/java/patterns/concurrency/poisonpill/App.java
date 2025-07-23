package patterns.concurrency.poisonpill;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class App {
    public static void main(String[] args) {
        BlockingQueue<Message> queue = new LinkedBlockingQueue<>();
        final Message POISON_PILL = new Message("", true);

        // Consumidor
        Thread consumer = new Thread(() -> {
            try {
                while (true) {
                    Message msg = queue.take();
                    if (msg.isPoisonPill()) {
                        System.out.println("Consumidor recibió poison pill. Terminando...");
                        break;
                    }
                    System.out.println("Consumidor procesó mensaje: " + msg.getData());
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        consumer.start();

        // Productor
        new Thread(() -> {
            try {
                for (int i = 0; i < 5; i++) {
                    queue.put(new Message("Mensaje " + i, false));
                    Thread.sleep(300);
                }
                queue.put(POISON_PILL); // señal de terminación
                System.out.println("Productor envió poison pill.");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }).start();
    }
}
