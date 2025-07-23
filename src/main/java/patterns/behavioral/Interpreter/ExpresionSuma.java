package patterns.behavioral.Interpreter;

public class ExpresionSuma implements Expresion {
    private final Expresion izquierda;
    private final Expresion derecha;

    public ExpresionSuma(Expresion izquierda, Expresion derecha) {
        this.izquierda = izquierda;
        this.derecha = derecha;
    }

    @Override
    public int interpretar() {
        return izquierda.interpretar() + derecha.interpretar();
    }
}

