package patterns.messaging.competingconsumers;

public class Worker extends Thread {
    private final MessageQueue queue;
    private final String name;

    public Worker(String name, MessageQueue queue) {
        this.name = name;
        this.queue = queue;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Message msg = queue.receive();
                System.out.println(name + " procesando: " + msg.getContent());
                Thread.sleep(500); // Simula procesamiento
            }
        } catch (InterruptedException e) {
            System.out.println(name + " detenido");
        }
    }
}
