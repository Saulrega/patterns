package patterns.concurrency.guardedblocks;

import java.util.LinkedList;
import java.util.Queue;

public class GuardedBuffer<T> {
    private final Queue<T> queue = new LinkedList<>();
    private final int capacity;

    public GuardedBuffer(int capacity) {
        this.capacity = capacity;
    }

    public synchronized void put(T item) throws InterruptedException {
        while (queue.size() == capacity) {
            wait(); // espera espacio
        }
        queue.offer(item);
        notifyAll(); // despierta consumidores
    }

    public synchronized T take() throws InterruptedException {
        while (queue.isEmpty()) {
            wait(); // espera mensaje
        }
        T item = queue.poll();
        notifyAll(); // despierta productores
        return item;
    }
}
