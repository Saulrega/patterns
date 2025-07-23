package patterns.data_access.rowdatagateway;

import java.util.*;

public class ClienteStore {
    private static final Map<Integer, ClienteGateway> tabla = new HashMap<>();
    private static int secuencia = 1;

    public static ClienteGateway crear(String nombre) {
        ClienteGateway c = new ClienteGateway(secuencia++, nombre);
        save(c);
        return c;
    }

    public static void save(ClienteGateway cliente) {
        tabla.put(cliente.getId(), cliente);
        System.out.println("Guardado: " + cliente);
    }

    public static ClienteGateway findById(int id) {
        return tabla.get(id);
    }

    public static void delete(int id) {
        tabla.remove(id);
        System.out.println("Eliminado cliente con ID: " + id);
    }

    public static Collection<ClienteGateway> findAll() {
        return tabla.values();
    }
}

