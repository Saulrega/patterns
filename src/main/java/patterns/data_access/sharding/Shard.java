package patterns.data_access.sharding;

import java.util.HashMap;
import java.util.Map;

public class Shard {
    private final String nombre;
    private final Map<Integer, Cliente> almacenamiento = new HashMap<>();

    public Shard(String nombre) {
        this.nombre = nombre;
    }

    public void guardar(Cliente cliente) {
        almacenamiento.put(cliente.getId(), cliente);
        System.out.println("Guardado en " + nombre + ": " + cliente);
    }

    public Cliente obtener(int id) {
        return almacenamiento.get(id);
    }

    public String getNombre() { return nombre; }
}
