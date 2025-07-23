package patterns.data_access.serializedlob;

public class Cliente {
    private String nombre;
    private String correo;

    public Cliente() {}
    public Cliente(String nombre, String correo) {
        this.nombre = nombre;
        this.correo = correo;
    }

    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }

    @Override
    public String toString() {
        return "Cliente{nombre='" + nombre + "', correo='" + correo + "'}";
    }
}

