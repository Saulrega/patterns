package patterns.data_access.versionnumber;

import java.util.HashMap;
import java.util.Map;

public class ProductoRepository {
    private final Map<Integer, Producto> tabla = new HashMap<>();

    public void insertar(Producto producto) {
        tabla.put(producto.getId(), producto);
    }

    public Producto obtenerPorId(int id) {
        Producto p = tabla.get(id);
        return new Producto(p.getId(), p.getNombre(), p.getVersion()); // copia defensiva
    }

    public void actualizar(Producto producto) {
        Producto actual = tabla.get(producto.getId());
        if (actual.getVersion() != producto.getVersion()) {
            throw new RuntimeException("Conflicto de versión detectado");
        }

        producto.setVersion(producto.getVersion() + 1);
        tabla.put(producto.getId(), producto);
        System.out.println("Producto actualizado: " + producto);
    }
}

