package patterns.behavioral.memento;

import java.util.Stack;

public class Historial {
    private final Stack<TextoMemento> cambios = new Stack<>();

    public void guardarEstado(TextoMemento memento) {
        cambios.push(memento);
    }

    public TextoMemento deshacer() {
        return cambios.isEmpty() ? new TextoMemento("") : cambios.pop();
    }
}

