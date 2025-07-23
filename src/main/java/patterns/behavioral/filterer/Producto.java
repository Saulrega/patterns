package patterns.behavioral.filterer;

public class Producto {
    private String nombre;
    private String categoria;
    private double precio;
    private boolean disponible;

    public Producto(String nombre, String categoria, double precio, boolean disponible) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.disponible = disponible;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public double getPrecio() {
        return precio;
    }

    public boolean isDisponible() {
        return disponible;
    }

    @Override
    public String toString() {
        return nombre + " (" + categoria + ") - $" + precio + " - " + (disponible ? "Disponible" : "No disponible");
    }
}
