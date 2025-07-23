package patterns.concurrency.readwritelock;

import java.util.concurrent.locks.ReentrantReadWriteLock;

public class SharedData {
    private int value = 0;
    private final ReentrantReadWriteLock rwLock = new ReentrantReadWriteLock();

    public int read() {
        rwLock.readLock().lock();
        try {
            return value;
        } finally {
            rwLock.readLock().unlock();
        }
    }

    public void write(int newValue) {
        rwLock.writeLock().lock();
        try {
            this.value = newValue;
        } finally {
            rwLock.writeLock().unlock();
        }
    }
}
