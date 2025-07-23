package patterns.functional.lazyevaluation;

public class App {
    public static void main(String[] args) {
        LazyValue<Integer> lazy = new LazyValue<>(HeavyComputation::compute);

        System.out.println("LazyValue creado. Nada ejecutado aún.");

        // Primera vez: evalúa
        System.out.println("Valor 1: " + lazy.get());

        // Segunda vez: usa cache
        System.out.println("Valor 2: " + lazy.get());
    }
}
