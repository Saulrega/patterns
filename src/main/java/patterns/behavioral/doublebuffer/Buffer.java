package patterns.behavioral.doublebuffer;

public class Buffer {
    private final String nombre;
    private String contenido = "";

    public Buffer(String nombre) {
        this.nombre = nombre;
    }

    public void dibujar(String figura) {
        this.contenido = figura;
    }

    public String obtenerContenido() {
        return contenido;
    }

    public String getNombre() {
        return nombre;
    }
}

