package patterns.messaging.competingconsumers;

public class App {
    public static void main(String[] args) throws InterruptedException {
        MessageQueue queue = new MessageQueue();

        // Inicia consumidores (workers)
        Worker w1 = new Worker("Worker-1", queue);
        Worker w2 = new Worker("Worker-2", queue);
        Worker w3 = new Worker("Worker-3", queue);

        w1.start();
        w2.start();
        w3.start();

        // Envia mensajes
        for (int i = 1; i <= 10; i++) {
            queue.send(new Message("Mensaje " + i));
            Thread.sleep(100); // Simula flujo de llegada
        }

        Thread.sleep(3000);
        w1.interrupt();
        w2.interrupt();
        w3.interrupt();
    }
}
