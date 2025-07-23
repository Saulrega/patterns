package patterns.architectural.cqrs.command;

public class CreateProductCommand {
    public final String id;
    public final String nombre;
    public final double precio;

    public CreateProductCommand(String id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }
}
