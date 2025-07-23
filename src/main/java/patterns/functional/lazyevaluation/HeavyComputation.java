package patterns.functional.lazyevaluation;

public class HeavyComputation {
    public static Integer compute() {
        System.out.println("Ejecutando operación costosa...");
        try {
            Thread.sleep(1000); // Simula delay
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return 42;
    }
}
