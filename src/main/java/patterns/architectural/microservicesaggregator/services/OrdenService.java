package patterns.architectural.microservicesaggregator.services;

import patterns.architectural.microservicesaggregator.model.Orden;

import java.util.List;

public class OrdenService {
    private final List<Orden> ordenes = List.of(
            new Orden("o1", "1", "Teclado"),
            new Orden("o2", "1", "Monitor"),
            new Orden("o3", "2", "Mouse")
    );

    public List<Orden> obtenerPorUsuarioId(String usuarioId) {
        return ordenes.stream()
                .filter(o -> o.getUsuarioId().equals(usuarioId))
                .toList();
    }
}
