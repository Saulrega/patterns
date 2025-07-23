package patterns.data_access.unitofwork;

import java.util.*;

public class ClienteRepository {
    private final Map<Integer, Cliente> tabla = new HashMap<>();
    private int secuencia = 1;

    public Cliente crear(String nombre) {
        return new Cliente(secuencia++, nombre);
    }

    public void insertar(Cliente cliente) {
        tabla.put(cliente.getId(), cliente);
        System.out.println("INSERT: " + cliente);
    }

    public void actualizar(Cliente cliente) {
        tabla.put(cliente.getId(), cliente);
        System.out.println("UPDATE: " + cliente);
    }

    public void eliminar(Cliente cliente) {
        tabla.remove(cliente.getId());
        System.out.println("DELETE: " + cliente);
    }

    public Collection<Cliente> obtenerTodos() {
        return tabla.values();
    }
}

