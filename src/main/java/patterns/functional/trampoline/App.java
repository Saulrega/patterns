package patterns.functional.trampoline;

public class App {
    public static void main(String[] args) {
        long N = 100_000L;
        long result = SumTailRec.sum(0, N).run();
        System.out.println("Suma de 1 a " + N + ": " + result);
    }
}
