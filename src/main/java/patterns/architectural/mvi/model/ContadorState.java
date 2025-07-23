package patterns.architectural.mvi.model;

public record ContadorState(int valor) {
    @Override
    public String toString() {
        return "🧮 Valor actual: " + valor;
    }
}
