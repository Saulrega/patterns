package patterns.data_access.singletableinheritance;


public abstract class Empleado {
    protected int id;
    protected String nombre;

    public Empleado(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public abstract String getTipo();

    @Override
    public String toString() {
        return "Empleado{id=" + id + ", nombre='" + nombre + "', tipo=" + getTipo() + "}";
    }
}

