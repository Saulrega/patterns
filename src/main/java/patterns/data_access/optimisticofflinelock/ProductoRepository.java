package patterns.data_access.optimisticofflinelock;

import java.util.HashMap;
import java.util.Map;

public class ProductoRepository {

    private Map<Integer, Producto> db = new HashMap<>();

    public ProductoRepository() {
        db.put(1, new Producto(1, "Café", 10, 1));
    }

    public Producto obtenerPorId(int id) {
        Producto p = db.get(id);
        // Simula una copia para mantener la versión original intacta
        return new Producto(p.getId(), p.getNombre(), p.getStock(), p.getVersion());
    }

    public void actualizarProducto(Producto modificado) {
        Producto actual = db.get(modificado.getId());

        if (modificado.getVersion() != actual.getVersion()) {
            throw new RuntimeException("Error de concurrencia: los datos fueron modificados por otro proceso.");
        }

        // Simulamos incremento de versión
        modificado.setVersion(modificado.getVersion() + 1);
        db.put(modificado.getId(), modificado);

        System.out.println("Producto actualizado correctamente: " + modificado);
    }
}
