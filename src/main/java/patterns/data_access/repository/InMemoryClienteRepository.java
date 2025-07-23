package patterns.data_access.repository;

import java.util.*;

public class InMemoryClienteRepository implements ClienteRepository {
    private final Map<Integer, Cliente> almacenamiento = new HashMap<>();

    @Override
    public Optional<Cliente> obtenerPorId(int id) {
        return Optional.ofNullable(almacenamiento.get(id));
    }

    @Override
    public List<Cliente> obtenerTodos() {
        return new ArrayList<>(almacenamiento.values());
    }

    @Override
    public void guardar(Cliente cliente) {
        almacenamiento.put(cliente.getId(), cliente);
    }

    @Override
    public void eliminar(int id) {
        almacenamiento.remove(id);
    }
}
