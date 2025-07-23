package patterns.data_access.singletableinheritance;

public class Administrativo extends Empleado {
    private String departamento;

    public Administrativo(int id, String nombre, String departamento) {
        super(id, nombre);
        this.departamento = departamento;
    }

    public String getDepartamento() { return departamento; }

    @Override
    public String getTipo() {
        return "ADMINISTRATIVO";
    }
}

