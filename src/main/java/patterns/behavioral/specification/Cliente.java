package patterns.behavioral.specification;

public class Cliente {
    private final String nombre;
    private final int edad;
    private final boolean premium;

    public Cliente(String nombre, int edad, boolean premium) {
        this.nombre = nombre;
        this.edad = edad;
        this.premium = premium;
    }

    public int getEdad() {
        return edad;
    }

    public boolean esPremium() {
        return premium;
    }

    public String getNombre() {
        return nombre;
    }
}

