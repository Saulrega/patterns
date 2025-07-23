package patterns.functional.thunk;

public class App {
    public static void main(String[] args) {
        // Creamos un thunk que encapsula la operación costosa
        Thunk<Integer> computationThunk = () -> HeavyComputation.compute(5);

        System.out.println("Thunk creado. Todavía no se ejecutó el cálculo.");

        // Ejecutamos el thunk cuando realmente lo necesitamos
        Integer result = computationThunk.evaluate();

        System.out.println("Resultado: " + result);


        // Ejemplo con lazy thunk
        LazyThunk<Integer> lazy = new LazyThunk<>(() -> HeavyComputation.compute(7));

        System.out.println("Thunk lazy creado. Sin ejecución aún.");

        // Primer llamado: ejecuta y guarda
        System.out.println("Primer get(): " + lazy.get());

        // Segundo llamado: usa cache
        System.out.println("Segundo get(): " + lazy.get());
    }
}
