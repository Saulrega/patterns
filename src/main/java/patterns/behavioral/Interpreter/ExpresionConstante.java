package patterns.behavioral.Interpreter;

public class ExpresionConstante implements Expresion {
    private final int valor;

    public ExpresionConstante(int valor) {
        this.valor = valor;
    }

    @Override
    public int interpretar() {
        return valor;
    }
}

