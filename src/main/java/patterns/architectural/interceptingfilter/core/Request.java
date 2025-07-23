package patterns.architectural.interceptingfilter.core;

public class Request {
    private final String usuario;
    private final String contenido;

    public Request(String usuario, String contenido) {
        this.usuario = usuario;
        this.contenido = contenido;
    }

    public String getUsuario() { return usuario; }
    public String getContenido() { return contenido; }
}
