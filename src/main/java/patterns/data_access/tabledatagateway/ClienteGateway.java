package patterns.data_access.tabledatagateway;

import java.util.*;

public class ClienteGateway {
    private final Map<Integer, Cliente> tablaClientes = new HashMap<>();
    private int secuencia = 1;

    public Cliente insertar(String nombre) {
        Cliente cliente = new Cliente(secuencia++, nombre);
        tablaClientes.put(cliente.getId(), cliente);
        System.out.println("Insertado: " + cliente);
        return cliente;
    }

    public Cliente buscarPorId(int id) {
        return tablaClientes.get(id);
    }

    public List<Cliente> obtenerTodos() {
        return new ArrayList<>(tablaClientes.values());
    }

    public void actualizar(int id, String nuevoNombre) {
        Cliente cliente = tablaClientes.get(id);
        if (cliente != null) {
            tablaClientes.put(id, new Cliente(id, nuevoNombre));
            System.out.println("Actualizado cliente " + id + " → nombre: " + nuevoNombre);
        }
    }

    public void eliminar(int id) {
        tablaClientes.remove(id);
        System.out.println("Cliente eliminado: " + id);
    }
}

