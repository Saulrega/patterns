package patterns.behavioral.property;

public class PersonajeJuego {
    private final String nombre;
    private final PropertyContainer propiedades;

    public PersonajeJuego(String nombre) {
        this.nombre = nombre;
        this.propiedades = new PropertyContainer();
    }

    public String getNombre() {
        return nombre;
    }

    public PropertyContainer getPropiedades() {
        return propiedades;
    }
}

