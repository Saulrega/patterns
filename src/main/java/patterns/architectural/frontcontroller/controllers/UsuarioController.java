package patterns.architectural.frontcontroller.controllers;

import patterns.architectural.frontcontroller.core.Request;
import patterns.architectural.frontcontroller.core.Response;

public class UsuarioController {
    public void mostrarUsuario(Request request, Response response) {
        response.setContenido("👤 Mostrando datos del usuario");
    }
}
