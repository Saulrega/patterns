package patterns.behavioral.property;

import java.util.HashMap;
import java.util.Map;

public class PropertyContainer {
    private final Map<String, Object> propiedades = new HashMap<>();

    public void agregar(String clave, Object valor) {
        propiedades.put(clave, valor);
    }

    public Object obtener(String clave) {
        return propiedades.get(clave);
    }

    public boolean contiene(String clave) {
        return propiedades.containsKey(clave);
    }

    public void eliminar(String clave) {
        propiedades.remove(clave);
    }

    public Map<String, Object> obtenerTodas() {
        return propiedades;
    }
}

