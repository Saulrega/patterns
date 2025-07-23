package patterns.architectural.frontcontroller.core;

import patterns.architectural.frontcontroller.controllers.*;

public class FrontController {
    private final UsuarioController usuarioController = new UsuarioController();
    private final ProductoController productoController = new ProductoController();

    public void handle(Request request, Response response) {
        System.out.println("🔌 [FrontController] Ruta recibida: " + request.getRuta());

        switch (request.getRuta()) {
            case "/usuario":
                usuarioController.mostrarUsuario(request, response);
                break;
            case "/producto":
                productoController.mostrarProducto(request, response);
                break;
            default:
                response.setContenido("❌ Ruta no encontrada: " + request.getRuta());
        }

        response.render();
    }
}
