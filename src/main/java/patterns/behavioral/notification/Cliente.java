package patterns.behavioral.notification;

public class Cliente {
    private final String nombre;
    private final String email;
    private final int edad;

    public Cliente(String nombre, String email, int edad) {
        this.nombre = nombre;
        this.email = email;
        this.edad = edad;
    }

    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public int getEdad() { return edad; }
}

