package patterns.integration.ambassador;

public class RemoteService {
    public String call() throws Exception {
        // Simula delay aleatorio
        Thread.sleep((long) (Math.random() * 1500));
        if (Math.random() < 0.5) {
            throw new RuntimeException("Falla en servicio remoto");
        }
        return "Respuesta OK";
    }
}
