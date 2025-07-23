package patterns.functional.memorization;

public class App {
    public static void main(String[] args) {
        Fibonacci fibonacci = new Fibonacci();

        long start = System.currentTimeMillis();
        System.out.println("Fibonacci(40): " + fibonacci.compute(40));
        long end = System.currentTimeMillis();
        System.out.println("Tiempo de cálculo: " + (end - start) + " ms");

        // Segunda vez debería ser instantáneo
        start = System.currentTimeMillis();
        System.out.println("Fibonacci(40) (cache): " + fibonacci.compute(40));
        end = System.currentTimeMillis();
        System.out.println("Tiempo de cálculo: " + (end - start) + " ms");
    }
}
