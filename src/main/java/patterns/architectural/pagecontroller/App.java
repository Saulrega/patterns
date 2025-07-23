package patterns.architectural.pagecontroller;

import patterns.architectural.pagecontroller.controllers.*;
import patterns.architectural.pagecontroller.core.*;

public class App {
    public static void main(String[] args) {
        manejarRuta(new Request("/producto"));
        manejarRuta(new Request("/cliente"));
        manejarRuta(new Request("/no-existe"));
    }

    private static void manejarRuta(Request req) {
        Response res = new Response();

        switch (req.getRuta()) {
            case "/producto" -> new ProductoPageController().handle(req, res);
            case "/cliente"  -> new ClientePageController().handle(req, res);
            default          -> {
                res.setContenido("❌ Página no encontrada: " + req.getRuta());
                res.render();
            }
        }
    }
}
