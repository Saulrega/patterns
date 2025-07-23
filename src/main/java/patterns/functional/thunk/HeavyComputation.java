package patterns.functional.thunk;

public class HeavyComputation {
    public static Integer compute(int input) {
        System.out.println("Realizando cálculo pesado para " + input);
        try {
            Thread.sleep(1000); // Simula cálculo costoso
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return input * 10;
    }
}
