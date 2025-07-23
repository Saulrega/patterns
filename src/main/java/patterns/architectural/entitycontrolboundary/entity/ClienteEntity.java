package patterns.architectural.entitycontrolboundary.entity;

public class ClienteEntity {
    private final String nombre;
    private final String correo;

    public ClienteEntity(String nombre, String correo) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre obligatorio");
        }
        if (!correo.contains("@")) {
            throw new IllegalArgumentException("Correo inválido");
        }

        this.nombre = nombre;
        this.correo = correo;
    }

    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }

    @Override
    public String toString() {
        return "Cliente{" + "nombre='" + nombre + "', correo='" + correo + "'}";
    }
}
