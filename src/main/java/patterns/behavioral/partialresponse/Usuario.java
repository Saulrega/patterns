package patterns.behavioral.partialresponse;

public class Usuario {
    private final String nombre;
    private final String email;
    private final String telefono;
    private final String direccion;

    public Usuario(String nombre, String email, String telefono, String direccion) {
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public String getTelefono() { return telefono; }
    public String getDireccion() { return direccion; }
}

