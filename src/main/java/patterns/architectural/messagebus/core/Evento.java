package patterns.architectural.messagebus.core;

public class Evento {
    private final String tipo;
    private final String mensaje;

    public Evento(String tipo, String mensaje) {
        this.tipo = tipo;
        this.mensaje = mensaje;
    }

    public String getTipo() { return tipo; }
    public String getMensaje() { return mensaje; }
}
