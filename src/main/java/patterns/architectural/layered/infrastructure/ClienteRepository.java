package patterns.architectural.layered.infrastructure;

import patterns.architectural.layered.domain.Cliente;

import java.util.*;

public class ClienteRepository {
    private final Map<String, Cliente> db = new HashMap<>();

    public void guardar(Cliente cliente) {
        db.put(cliente.getId(), cliente);
    }

    public List<Cliente> obtenerTodos() {
        return new ArrayList<>(db.values());
    }
}
