package patterns.architectural.mvi.app;

import patterns.architectural.mvi.model.ContadorState;
import patterns.architectural.mvi.intent.ContadorIntent;
import patterns.architectural.mvi.reducer.ContadorReducer;
import patterns.architectural.mvi.view.ContadorView;

public class App {
    public static void main(String[] args) {
        ContadorState estado = new ContadorState(0);
        ContadorReducer reducer = new ContadorReducer();
        ContadorView view = new ContadorView();

        estado = reducer.reducir(estado, ContadorIntent.INCREMENTAR);
        view.render(estado);

        estado = reducer.reducir(estado, ContadorIntent.INCREMENTAR);
        view.render(estado);

        estado = reducer.reducir(estado, ContadorIntent.DECREMENTAR);
        view.render(estado);

        estado = reducer.reducir(estado, ContadorIntent.RESET);
        view.render(estado);
    }
}
