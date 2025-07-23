package patterns.performance_optimization.lazyloading;

public class HeavyResource {
    public HeavyResource() {
        System.out.println("Cargando HeavyResource (esto toma tiempo)...");
        try {
            Thread.sleep(2000); // Simula carga costosa
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("HeavyResource listo!");
    }

    public void operation() {
        System.out.println("Ejecutando operación en HeavyResource");
    }
}
