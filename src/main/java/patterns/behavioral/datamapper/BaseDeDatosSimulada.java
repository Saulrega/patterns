package patterns.behavioral.datamapper;

import java.util.HashMap;
import java.util.Map;

public class BaseDeDatosSimulada {
    private static final Map<Integer, String> usuarios = new HashMap<>();

    public static Map<Integer, String> obtenerTablaUsuarios() {
        return usuarios;
    }
}

