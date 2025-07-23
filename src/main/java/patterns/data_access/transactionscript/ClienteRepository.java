package patterns.data_access.transactionscript;

import java.util.*;

public class ClienteRepository {
    private final Map<Integer, Cliente> db = new HashMap<>();
    private int secuencia = 1;

    public Cliente guardar(String nombre) {
        Cliente cliente = new Cliente(secuencia++, nombre);
        db.put(cliente.getId(), cliente);
        return cliente;
    }

    public Cliente buscarPorId(int id) {
        return db.get(id);
    }

    public Collection<Cliente> obtenerTodos() {
        return db.values();
    }
}
