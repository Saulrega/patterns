package patterns.resilience.queuebasedloadleveling;

public class App {
    public static void main(String[] args) throws InterruptedException {
        WorkQueue queue = new WorkQueue();
        queue.startWorker();

        // Simula pico de tráfico
        for (int i = 0; i < 10; i++) {
            queue.enqueue("Tarea " + i);
            Thread.sleep(200); // Productor más rápido que consumidor
        }
    }
}
