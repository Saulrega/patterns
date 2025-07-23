package patterns.architectural.microservicesaggregator.services;

import patterns.architectural.microservicesaggregator.model.Usuario;

import java.util.Map;

public class UsuarioService {
    private final Map<String, Usuario> usuarios = Map.of(
            "1", new Usuario("1", "Sofía"),
            "2", new Usuario("2", "Carlos")
    );

    public Usuario obtenerPorId(String id) {
        return usuarios.get(id);
    }
}
