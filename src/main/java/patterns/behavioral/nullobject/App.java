package patterns.behavioral.nullobject;

import java.util.HashMap;
import java.util.Map;

public class App {
    private static final Map<String, ServicioMensaje> usuarios = new HashMap<>();

    static {
        usuarios.put("ana", new MensajeReal("Ana"));
        usuarios.put("bruno", new MensajeReal("Bruno"));
        // clara no está registrada → se usará Null Object
    }

    public static ServicioMensaje obtenerServicio(String usuario) {
        return usuarios.getOrDefault(usuario.toLowerCase(), new MensajeNulo());
    }

    public static void main(String[] args) {
        ServicioMensaje servicio1 = obtenerServicio("Ana");
        servicio1.enviar("Hola Ana!");

        ServicioMensaje servicio2 = obtenerServicio("Clara");
        servicio2.enviar("Hola Clara!");
    }
}

