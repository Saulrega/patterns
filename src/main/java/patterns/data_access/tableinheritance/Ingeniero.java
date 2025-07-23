package patterns.data_access.tableinheritance;

public class Ingeniero extends Empleado {
    private String lenguaje;

    public Ingeniero(int id, String nombre, String lenguaje) {
        super(id, nombre);
        this.lenguaje = lenguaje;
    }

    public String getLenguaje() { return lenguaje; }

    @Override
    public String getTipo() {
        return "INGENIERO";
    }
}
