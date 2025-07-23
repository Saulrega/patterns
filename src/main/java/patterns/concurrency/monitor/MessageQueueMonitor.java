package patterns.concurrency.monitor;

import java.util.LinkedList;
import java.util.Queue;

public class MessageQueueMonitor {
    private final Queue<String> queue = new LinkedList<>();
    private final int capacity;

    public MessageQueueMonitor(int capacity) {
        this.capacity = capacity;
    }

    public synchronized void put(String message) throws InterruptedException {
        while (queue.size() == capacity) {
            wait();
        }
        queue.offer(message);
        System.out.println(Thread.currentThread().getName() + " puso mensaje: " + message);
        notifyAll();
    }

    public synchronized String take() throws InterruptedException {
        while (queue.isEmpty()) {
            wait();
        }
        String msg = queue.poll();
        System.out.println(Thread.currentThread().getName() + " tomó mensaje: " + msg);
        notifyAll();
        return msg;
    }
}
