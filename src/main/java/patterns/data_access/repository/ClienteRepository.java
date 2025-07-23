package patterns.data_access.repository;

import java.util.List;
import java.util.Optional;

public interface ClienteRepository {
    Optional<Cliente> obtenerPorId(int id);
    List<Cliente> obtenerTodos();
    void guardar(Cliente cliente);
    void eliminar(int id);
}
