package patterns.data_access.versionnumber;

public class Producto {
    private int id;
    private String nombre;
    private int version;

    public Producto(int id, String nombre, int version) {
        this.id = id;
        this.nombre = nombre;
        this.version = version;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public int getVersion() { return version; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setVersion(int version) { this.version = version; }

    @Override
    public String toString() {
        return "Producto{id=" + id + ", nombre='" + nombre + "', version=" + version + "}";
    }
}

