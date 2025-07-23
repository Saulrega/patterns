package patterns.performance_optimization.bulkhead;

public class App {
    public static void main(String[] args) throws InterruptedException {
        Bulkhead bulkhead = new Bulkhead(2, 1); // 2 hilos para servicio, 1 para reporting

        // Simula 5 tareas de servicio
        for (int i = 0; i < 5; i++) {
            int id = i;
            bulkhead.submitServiceTask(() -> {
                System.out.println("Servicio tarea " + id + " ejecutándose");
                try { Thread.sleep(1000); } catch (InterruptedException e) {}
            });
        }

        // Simula 3 tareas de reporting
        for (int i = 0; i < 3; i++) {
            int id = i;
            bulkhead.submitReportingTask(() -> {
                System.out.println("Reporting tarea " + id + " ejecutándose");
                try { Thread.sleep(1000); } catch (InterruptedException e) {}
            });
        }

        // Espera para observar la salida
        Thread.sleep(5000);
        bulkhead.shutdown();
    }
}
