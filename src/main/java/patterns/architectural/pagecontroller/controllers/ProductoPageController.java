package patterns.architectural.pagecontroller.controllers;

import patterns.architectural.pagecontroller.core.*;

public class ProductoPageController {
    public void handle(Request req, Response res) {
        String datos = "📦 Producto: Mouse Gamer RGB";
        res.setContenido(datos);
        res.render();
    }
}
