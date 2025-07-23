package patterns.data_access.tableinheritance;

import java.util.*;

public class EmpleadoRepository {
    private final Map<Integer, String> tablaEmpleado = new HashMap<>(); // ID → nombre
    private final Map<Integer, String> tablaIngeniero = new HashMap<>(); // ID → lenguaje
    private final Map<Integer, String> tablaAdministrativo = new HashMap<>(); // ID → departamento

    public void guardar(Empleado empleado) {
        tablaEmpleado.put(empleado.getId(), empleado.getNombre());

        if (empleado instanceof Ingeniero i) {
            tablaIngeniero.put(i.getId(), i.getLenguaje());
        } else if (empleado instanceof Administrativo a) {
            tablaAdministrativo.put(a.getId(), a.getDepartamento());
        }

        System.out.println("Guardado: " + empleado);
    }

    public List<Empleado> obtenerTodos() {
        List<Empleado> lista = new ArrayList<>();

        for (Map.Entry<Integer, String> e : tablaEmpleado.entrySet()) {
            int id = e.getKey();
            String nombre = e.getValue();

            if (tablaIngeniero.containsKey(id)) {
                lista.add(new Ingeniero(id, nombre, tablaIngeniero.get(id)));
            } else if (tablaAdministrativo.containsKey(id)) {
                lista.add(new Administrativo(id, nombre, tablaAdministrativo.get(id)));
            }
        }

        return lista;
    }
}
