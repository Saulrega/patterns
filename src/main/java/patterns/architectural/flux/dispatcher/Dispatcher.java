package patterns.architectural.flux.dispatcher;

import patterns.architectural.flux.action.Action;
import patterns.architectural.flux.store.ContadorStore;

import java.util.ArrayList;
import java.util.List;

public class Dispatcher {
    private final List<ContadorStore> stores = new ArrayList<>();

    public void registrarStore(ContadorStore store) {
        stores.add(store);
    }

    public void dispatch(Action action) {
        for (ContadorStore store : stores) {
            store.onAction(action);
        }
    }
}
