package patterns.behavioral.collectingparameter;

import java.util.ArrayList;
import java.util.List;

public class Departamento {
    private final String nombre;
    private final List<Empleado> empleados = new ArrayList<>();
    private final List<Departamento> subDepartamentos = new ArrayList<>();

    public Departamento(String nombre) {
        this.nombre = nombre;
    }

    public void agregarEmpleado(Empleado e) {
        empleados.add(e);
    }

    public void agregarSubDepartamento(Departamento d) {
        subDepartamentos.add(d);
    }

    public void recolectarSalarios(List<Double> contenedor) {
        for (Empleado e : empleados) {
            contenedor.add(e.getSalario());
        }

        for (Departamento sub : subDepartamentos) {
            sub.recolectarSalarios(contenedor); // recursión con parámetro recolector
        }
    }

    public String getNombre() {
        return nombre;
    }
}

