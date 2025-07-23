package patterns.architectural.eventdriven.model;

public class Pedido {
    private final String id;
    private final String producto;
    private final int cantidad;

    public Pedido(String id, String producto, int cantidad) {
        this.id = id;
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public String getId() { return id; }
    public String getProducto() { return producto; }
    public int getCantidad() { return cantidad; }

    @Override
    public String toString() {
        return "Pedido{id='" + id + "', producto='" + producto + "', cantidad=" + cantidad + '}';
    }
}
