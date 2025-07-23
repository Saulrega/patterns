package patterns.concurrency.scheduler;

import java.util.concurrent.*;

public class App {
    public static void main(String[] args) throws InterruptedException {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);

        // Tarea periódica cada 1 segundo
        scheduler.scheduleAtFixedRate(() -> {
            System.out.println("Tarea periódica ejecutada: " + System.currentTimeMillis());
        }, 0, 1, TimeUnit.SECONDS);

        // Tarea única programada para 5 segundos en el futuro
        scheduler.schedule(() -> {
            System.out.println("Tarea única ejecutada luego de 5 segundos");
        }, 5, TimeUnit.SECONDS);

        // Dejar correr 10 segundos
        Thread.sleep(10000);

        scheduler.shutdown();
        System.out.println("Scheduler apagado");
    }
}
