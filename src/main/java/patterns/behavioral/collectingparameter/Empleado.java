package patterns.behavioral.collectingparameter;

public class Empleado {
    private final String nombre;
    private final double salario;

    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }

    public double getSalario() {
        return salario;
    }

    @Override
    public String toString() {
        return nombre + " ($" + salario + ")";
    }
}

