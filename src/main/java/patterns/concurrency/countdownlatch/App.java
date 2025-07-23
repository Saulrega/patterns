package patterns.concurrency.countdownlatch;

import java.util.concurrent.CountDownLatch;

public class App {
    public static void main(String[] args) throws InterruptedException {
        int numWorkers = 3;
        CountDownLatch latch = new CountDownLatch(numWorkers);

        for (int i = 0; i < numWorkers; i++) {
            final int workerId = i;
            new Thread(() -> {
                System.out.println("Trabajador " + workerId + " trabajando...");
                try {
                    Thread.sleep(1000 + (int)(Math.random() * 1000));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.println("Trabajador " + workerId + " completó tarea");
                latch.countDown();
            }).start();
        }

        System.out.println("Hilo principal esperando que trabajadores terminen...");
        latch.await();
        System.out.println("Todos los trabajadores completaron. Continuando en hilo principal...");
    }
}
