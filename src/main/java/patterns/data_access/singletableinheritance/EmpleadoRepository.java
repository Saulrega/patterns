package patterns.data_access.singletableinheritance;

import java.util.ArrayList;
import java.util.List;

public class EmpleadoRepository {
    private final List<Empleado> tablaUnica = new ArrayList<>();

    public void guardar(Empleado e) {
        tablaUnica.add(e);
        System.out.println("Guardado: " + e);
    }

    public List<Empleado> obtenerTodos() {
        return tablaUnica;
    }

    public List<Empleado> obtenerPorTipo(String tipo) {
        return tablaUnica.stream()
                .filter(e -> e.getTipo().equals(tipo))
                .toList();
    }
}

