package patterns.messaging.partitionedchannel;

import java.util.concurrent.BlockingQueue;

public class Worker extends Thread {
    private final BlockingQueue<Message> queue;
    private final String name;

    public Worker(String name, BlockingQueue<Message> queue) {
        this.name = name;
        this.queue = queue;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Message msg = queue.take();
                System.out.println(name + " procesando (" + msg.getKey() + "): " + msg.getContent());
                Thread.sleep(300);
            }
        } catch (InterruptedException e) {
            System.out.println(name + " detenido");
        }
    }
}
