package patterns.resilience.timeout;

public class SlowService {
    public String call() throws InterruptedException {
        Thread.sleep(5000); // Simula servicio muy lento
        return "Respuesta exitosa!";
    }
}
