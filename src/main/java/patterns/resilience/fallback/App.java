package patterns.resilience.fallback;

public class App {
    public static void main(String[] args) {
        RemoteService remote = new RemoteService();
        FallbackService fallback = new FallbackService(remote);

        for (int i = 0; i < 5; i++) {
            String data = fallback.fetchDataWithFallback();
            System.out.println("Respuesta: " + data);
        }
    }
}
