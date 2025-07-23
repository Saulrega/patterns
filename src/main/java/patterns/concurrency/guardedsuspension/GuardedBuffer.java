package patterns.concurrency.guardedsuspension;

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
            wait(); // espera espacio libre
        }
        queue.offer(item);
        notifyAll(); // despierta consumidores esperando
    }

    public synchronized T take() throws InterruptedException {
        while (queue.isEmpty()) {
            wait(); // espera hasta que haya elementos
        }
        T item = queue.poll();
        notifyAll(); // despierta productores esperando
        return item;
    }
}
