package patterns.architectural.frontcontroller.controllers;

import patterns.architectural.frontcontroller.core.Request;
import patterns.architectural.frontcontroller.core.Response;

public class ProductoController {
    public void mostrarProducto(Request request, Response response) {
        response.setContenido("📦 Mostrando información del producto");
    }
}
