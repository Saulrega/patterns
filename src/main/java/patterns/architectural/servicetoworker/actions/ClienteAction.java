package patterns.architectural.servicetoworker.actions;

import patterns.architectural.servicetoworker.core.*;

public class ClienteAction implements Action {
    public void ejecutar(Request req, Response res) {
        res.setContenido("👤 Cliente: Ana Gómez");
    }
}
