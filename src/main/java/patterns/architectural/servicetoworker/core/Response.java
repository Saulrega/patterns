package patterns.architectural.servicetoworker.core;

public class Response {
    private String contenido;

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public void render() {
        System.out.println("📄 Vista: " + contenido);
    }
}
