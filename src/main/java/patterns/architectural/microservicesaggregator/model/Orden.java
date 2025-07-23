package patterns.architectural.microservicesaggregator.model;

public class Orden {
    private final String id;
    private final String usuarioId;
    private final String producto;

    public Orden(String id, String usuarioId, String producto) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.producto = producto;
    }

    public String getUsuarioId() { return usuarioId; }

    @Override
    public String toString() {
        return "Orden{id='" + id + "', producto='" + producto + "'}";
    }
}
