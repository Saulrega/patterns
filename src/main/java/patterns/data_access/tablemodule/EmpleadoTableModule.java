package patterns.data_access.tablemodule;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class EmpleadoTableModule {
    private final List<Empleado> tabla = new ArrayList<>();

    public void agregarEmpleado(Empleado empleado) {
        tabla.add(empleado);
    }

    public List<Empleado> obtenerTodos() {
        return tabla;
    }

    public double calcularSalarioTotal() {
        return tabla.stream()
                .mapToDouble(Empleado::getSalario)
                .sum();
    }

    public List<Empleado> empleadosConSalarioMayorA(double limite) {
        return tabla.stream()
                .filter(e -> e.getSalario() > limite)
                .collect(Collectors.toList());
    }
}

