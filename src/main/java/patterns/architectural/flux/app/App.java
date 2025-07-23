package patterns.architectural.flux.app;

import patterns.architectural.flux.action.Action;
import patterns.architectural.flux.action.Action.ActionType;
import patterns.architectural.flux.dispatcher.Dispatcher;
import patterns.architectural.flux.store.ContadorStore;
import patterns.architectural.flux.view.ConsoleView;

public class App {
    public static void main(String[] args) {
        Dispatcher dispatcher = new Dispatcher();
        ContadorStore store = new ContadorStore();
        ConsoleView view = new ConsoleView();

        store.suscribir(view::render);
        dispatcher.registrarStore(store);

        dispatcher.dispatch(new Action(ActionType.INCREMENTAR));
        dispatcher.dispatch(new Action(ActionType.INCREMENTAR));
        dispatcher.dispatch(new Action(ActionType.DECREMENTAR));
        dispatcher.dispatch(new Action(ActionType.RESET));
    }
}
