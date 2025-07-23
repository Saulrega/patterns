package patterns.data_access.optimisticofflinelock;

public class Producto {
    private int id;
    private String nombre;
    private int stock;
    private int version;

    public Producto(int id, String nombre, int stock, int version) {
        this.id = id;
        this.nombre = nombre;
        this.stock = stock;
        this.version = version;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public int getStock() { return stock; }
    public int getVersion() { return version; }

    public void setStock(int stock) { this.stock = stock; }
    public void setVersion(int version) { this.version = version; }

    @Override
    public String toString() {
        return "Producto{id=" + id + ", nombre='" + nombre + "', stock=" + stock + ", version=" + version + "}";
    }
}
