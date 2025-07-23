package patterns.behavioral.Interpreter;

public class App {
    public static void main(String[] args) {
        // (5 + 3) * 2
        Expresion expresion = new ExpresionMultiplicacion(
                new ExpresionSuma(new ExpresionConstante(5), new ExpresionConstante(3)),
                new ExpresionConstante(2)
        );

        System.out.println("Resultado: " + expresion.interpretar()); // 16
    }
}

