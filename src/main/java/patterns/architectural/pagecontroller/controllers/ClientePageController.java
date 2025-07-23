package patterns.architectural.pagecontroller.controllers;

import patterns.architectural.pagecontroller.core.*;

public class ClientePageController {
    public void handle(Request req, Response res) {
        String datos = "👤 Cliente: Lucía García";
        res.setContenido(datos);
        res.render();
    }
}
