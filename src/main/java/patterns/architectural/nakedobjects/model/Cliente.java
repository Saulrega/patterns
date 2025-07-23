package patterns.architectural.nakedobjects.model;

public class Cliente {
    private String nombre;
    private String email;

    public Cliente(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
    }

    public String getNombre() { return nombre; }
    public String getEmail() { return email; }

    public void actualizarNombre(String nuevoNombre) {
        this.nombre = nuevoNombre;
    }

    public void actualizarEmail(String nuevoEmail) {
        this.email = nuevoEmail;
    }

    @Override
    public String toString() {
        return "👤 Cliente: " + nombre + " | Email: " + email;
    }
}
