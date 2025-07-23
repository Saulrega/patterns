package patterns.concurrency.phaser;

import java.util.concurrent.Phaser;

public class App {
    public static void main(String[] args) {
        int numWorkers = 3;
        Phaser phaser = new Phaser(numWorkers);

        for (int i = 0; i < numWorkers; i++) {
            final int workerId = i;
            new Thread(() -> {
                System.out.println("Trabajador " + workerId + " realizando fase 1");
                phaser.arriveAndAwaitAdvance();

                System.out.println("Trabajador " + workerId + " realizando fase 2");
                phaser.arriveAndAwaitAdvance();

                System.out.println("Trabajador " + workerId + " finalizó todas las fases");
            }).start();
        }
    }
}
