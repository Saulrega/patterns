package patterns.architectural.flux.store;

import patterns.architectural.flux.action.Action;
import java.util.function.Consumer;

public class ContadorStore {
    private int contador = 0;
    private Consumer<Integer> listener;

    public void onAction(Action action) {
        switch (action.type) {
            case INCREMENTAR -> contador++;
            case DECREMENTAR -> contador--;
            case RESET       -> contador = 0;
        }
        if (listener != null) {
            listener.accept(contador);
        }
    }

    public void suscribir(Consumer<Integer> listener) {
        this.listener = listener;
    }
}
