package patterns.concurrency.lockableobject;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class LockableResource {
    private final Lock lock = new ReentrantLock();
    private int counter = 0;

    public boolean tryLock() {
        return lock.tryLock();
    }

    public void unlock() {
        lock.unlock();
    }

    public void increment() {
        counter++;
        System.out.println(Thread.currentThread().getName() + " incrementó counter a: " + counter);
    }

    public int getCounter() {
        return counter;
    }
}
