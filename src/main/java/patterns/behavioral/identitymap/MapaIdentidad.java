package patterns.behavioral.identitymap;

import java.util.HashMap;
import java.util.Map;

public class MapaIdentidad {
    private final Map<Integer, Cliente> mapa = new HashMap<>();

    public Cliente obtener(int id) {
        return mapa.get(id);
    }

    public void registrar(Cliente cliente) {
        mapa.put(cliente.getId(), cliente);
    }

    public boolean contiene(int id) {
        return mapa.containsKey(id);
    }
}

