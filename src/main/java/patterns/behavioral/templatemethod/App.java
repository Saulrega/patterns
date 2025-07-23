package patterns.behavioral.templatemethod;

public class App {
    public static void main(String[] args) {
        RecetaBebidaCaliente cafe = new RecetaCafe();
        RecetaBebidaCaliente te = new RecetaTe();

        System.out.println("=== Preparar café ===");
        cafe.preparar();

        System.out.println("\n=== Preparar té ===");
        te.preparar();
    }
}

