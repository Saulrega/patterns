package patterns.concurrency.reentrantlock;

import java.util.concurrent.locks.ReentrantLock;

public class SharedResource {
    private final ReentrantLock lock = new ReentrantLock();

    public void doWork() {
        if (lock.tryLock()) {
            try {
                System.out.println(Thread.currentThread().getName() + " obtuvo el lock");
                Thread.sleep(500); // Simula trabajo en sección crítica
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                lock.unlock();
                System.out.println(Thread.currentThread().getName() + " liberó el lock");
            }
        } else {
            System.out.println(Thread.currentThread().getName() + " no pudo obtener el lock y sigue con otras cosas...");
        }
    }
}
