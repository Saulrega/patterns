package patterns.architectural.servicetoworker.actions;

import patterns.architectural.servicetoworker.core.*;

public class ProductoAction implements Action {
    public void ejecutar(Request req, Response res) {
        res.setContenido("🖥️ Producto: Teclado mecánico RGB");
    }
}
