package patterns.architectural.servicetoworker.core;

import patterns.architectural.servicetoworker.actions.*;

public class Dispatcher {
    public void handle(Request req, Response res) {
        Action action = switch (req.getPath()) {
            case "/producto" -> new ProductoAction();
            case "/cliente"  -> new ClienteAction();
            default          -> (r, s) -> s.setContenido("❌ Ruta no encontrada: " + req.getPath());
        };

        action.ejecutar(req, res);
        res.render();
    }
}
