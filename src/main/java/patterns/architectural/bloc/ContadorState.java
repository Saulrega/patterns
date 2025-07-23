package patterns.architectural.bloc;

public class ContadorState {
    private final int valor;

    public ContadorState(int valor) {
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return "ContadorState{valor=" + valor + '}';
    }
}
