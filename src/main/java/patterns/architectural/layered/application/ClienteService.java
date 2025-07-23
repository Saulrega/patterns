package patterns.architectural.layered.application;

import patterns.architectural.layered.domain.Cliente;
import patterns.architectural.layered.infrastructure.ClienteRepository;

import java.util.List;

public class ClienteService {
    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public void registrar(String id, String nombre) {
        Cliente cliente = new Cliente(id, nombre);
        repository.guardar(cliente);
    }

    public List<Cliente> listar() {
        return repository.obtenerTodos();
    }
}
