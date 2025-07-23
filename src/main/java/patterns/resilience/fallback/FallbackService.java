package patterns.resilience.fallback;

public class FallbackService {
    private final RemoteService service;

    public FallbackService(RemoteService service) {
        this.service = service;
    }

    public String fetchDataWithFallback() {
        try {
            return service.fetchData();
        } catch (Exception e) {
            System.out.println("Error al obtener datos: " + e.getMessage());
            return "Datos de respaldo (cache/local)";
        }
    }
}
