package patterns.integration.ambassador;

public class RemoteServiceAmbassador {
    private final RemoteService service;

    public RemoteServiceAmbassador(RemoteService service) {
        this.service = service;
    }

    public String safeCall() {
        int retries = 3;
        for (int i = 1; i <= retries; i++) {
            try {
                long start = System.currentTimeMillis();
                String result = service.call();
                long time = System.currentTimeMillis() - start;
                if (time > 1000) {
                    System.out.println("Warning: Llamada superó timeout esperado");
                }
                System.out.println("Intento " + i + " -> éxito");
                return result;
            } catch (Exception e) {
                System.out.println("Intento " + i + " falló: " + e.getMessage());
            }
        }
        return "ERROR: No se pudo obtener respuesta";
    }
}
