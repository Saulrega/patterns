package patterns.architectural.mvi.reducer;

import patterns.architectural.mvi.intent.ContadorIntent;
import patterns.architectural.mvi.model.ContadorState;

public class ContadorReducer {
    public ContadorState reducir(ContadorState estadoActual, ContadorIntent intent) {
        return switch (intent) {
            case INCREMENTAR -> new ContadorState(estadoActual.valor() + 1);
            case DECREMENTAR -> new ContadorState(estadoActual.valor() - 1);
            case RESET       -> new ContadorState(0);
        };
    }
}
