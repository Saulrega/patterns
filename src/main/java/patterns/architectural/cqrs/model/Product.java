package patterns.architectural.cqrs.model;

public class Product {
    private final String id;
    private final String nombre;
    private final double precio;

    public Product(String id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }

    @Override
    public String toString() {
        return "Product{id='" + id + "', nombre='" + nombre + "', precio=" + precio + '}';
    }
}
