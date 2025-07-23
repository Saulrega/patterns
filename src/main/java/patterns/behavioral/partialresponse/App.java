package patterns.behavioral.partialresponse;

import java.util.Set;

public class App {
    public static void main(String[] args) {
        Usuario usuario = new Usuario(
                "Saúl Regalado",
                "saul@email.com",
                "555-1234",
                "Calle Ficticia 123"
        );

        UsuarioService servicio = new UsuarioService();

        // Simula que el cliente pidió solo nombre y email
        Set<String> camposSolicitados = Set.of("nombre", "email");

        var respuesta = servicio.construirRespuestaParcial(usuario, camposSolicitados);
        JsonUtil.imprimirComoJson(respuesta);
    }
}

