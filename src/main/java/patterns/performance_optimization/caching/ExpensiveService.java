package patterns.performance_optimization.caching;

public class ExpensiveService {
    public String computeData(String param) {
        try {
            Thread.sleep(1000); // Simula operación costosa
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return "Resultado de " + param;
    }
}
