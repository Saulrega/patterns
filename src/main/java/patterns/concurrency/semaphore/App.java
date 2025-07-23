package patterns.concurrency.semaphore;

import java.util.concurrent.Semaphore;

public class App {
    public static void main(String[] args) {
        Semaphore semaphore = new Semaphore(2); // máximo 2 threads a la vez

        Runnable worker = () -> {
            try {
                System.out.println(Thread.currentThread().getName() + " esperando permiso...");
                semaphore.acquire();
                System.out.println(Thread.currentThread().getName() + " obtuvo permiso");
                Thread.sleep(1000); // simula trabajo
                System.out.println(Thread.currentThread().getName() + " liberando permiso");
                semaphore.release();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        for (int i = 0; i < 5; i++) {
            new Thread(worker, "Thread-" + i).start();
        }
    }
}
