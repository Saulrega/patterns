package patterns.architectural.microservicesaggregator.aggregator;

import patterns.architectural.microservicesaggregator.model.*;
import patterns.architectural.microservicesaggregator.services.*;

import java.util.List;

public class AggregatorService {
    private final UsuarioService usuarioService;
    private final OrdenService ordenService;

    public AggregatorService(UsuarioService usuarioService, OrdenService ordenService) {
        this.usuarioService = usuarioService;
        this.ordenService = ordenService;
    }

    public UsuarioConOrdenesDTO obtenerUsuarioConOrdenes(String usuarioId) {
        Usuario usuario = usuarioService.obtenerPorId(usuarioId);
        List<Orden> ordenes = ordenService.obtenerPorUsuarioId(usuarioId);
        return new UsuarioConOrdenesDTO(usuario, ordenes);
    }
}
