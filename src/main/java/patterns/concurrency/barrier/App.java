package patterns.concurrency.barrier;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

public class App {
    public static void main(String[] args) {
        int numWorkers = 3;
        CyclicBarrier barrier = new CyclicBarrier(numWorkers, () ->
                System.out.println(">>> Todos los trabajadores alcanzaron la barrera. Continuando a la siguiente fase...")
        );

        for (int i = 0; i < numWorkers; i++) {
            final int workerId = i;
            new Thread(() -> {
                try {
                    System.out.println("Trabajador " + workerId + " realizando fase 1...");
                    Thread.sleep(1000 + (int)(Math.random() * 1000));

                    System.out.println("Trabajador " + workerId + " esperando en barrera...");
                    barrier.await();

                    System.out.println("Trabajador " + workerId + " realizando fase 2...");
                } catch (InterruptedException | BrokenBarrierException e) {
                    e.printStackTrace();
                }
            }).start();
        }
    }
}
