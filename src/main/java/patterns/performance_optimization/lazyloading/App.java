package patterns.performance_optimization.lazyloading;

public class App {
    public static void main(String[] args) {
        LazyResourceLoader loader = new LazyResourceLoader();

        System.out.println("Aplicación iniciada.");

        System.out.println("Primer uso del recurso...");
        loader.operation(); // Aquí se inicializa

        System.out.println("Segundo uso del recurso...");
        loader.operation(); // Ya está inicializado
    }
}
