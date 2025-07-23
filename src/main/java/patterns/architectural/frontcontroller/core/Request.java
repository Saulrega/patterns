package patterns.architectural.frontcontroller.core;

public class Request {
    private final String ruta;

    public Request(String ruta) {
        this.ruta = ruta;
    }

    public String getRuta() {
        return ruta;
    }
}
