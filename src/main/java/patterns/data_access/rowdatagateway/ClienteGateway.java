package patterns.data_access.rowdatagateway;

public class ClienteGateway {
    private int id;
    private String nombre;

    public ClienteGateway(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    // Getters y Setters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public void guardar() {
        ClienteStore.save(this);
    }

    public void eliminar() {
        ClienteStore.delete(this.id);
    }

    @Override
    public String toString() {
        return "ClienteGateway{id=" + id + ", nombre='" + nombre + "'}";
    }
}

