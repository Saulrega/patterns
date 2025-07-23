package patterns.performance_optimization.caching;

public class App {
    public static void main(String[] args) {
        ExpensiveService service = new ExpensiveService();
        CachingProxy cache = new CachingProxy(service);

        long start = System.currentTimeMillis();
        System.out.println(cache.computeData("foo")); // Ejecuta servicio
        long duration1 = System.currentTimeMillis() - start;
        System.out.println("Duracion: " + duration1 + " ms");

        start = System.currentTimeMillis();
        System.out.println(cache.computeData("foo")); // Devuelve de cache
        long duration2 = System.currentTimeMillis() - start;
        System.out.println("Duracion: " + duration2 + " ms");
    }
}
