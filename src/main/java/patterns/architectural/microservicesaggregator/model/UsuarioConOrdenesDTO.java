package patterns.architectural.microservicesaggregator.model;

import java.util.List;

public class UsuarioConOrdenesDTO {
    private final Usuario usuario;
    private final List<Orden> ordenes;

    public UsuarioConOrdenesDTO(Usuario usuario, List<Orden> ordenes) {
        this.usuario = usuario;
        this.ordenes = ordenes;
    }

    @Override
    public String toString() {
        return "UsuarioConOrdenesDTO{" +
                "usuario=" + usuario +
                ", ordenes=" + ordenes +
                '}';
    }
}
