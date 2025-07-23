package patterns.architectural.clean.usecases;

import patterns.architectural.clean.entities.Usuario;
import patterns.architectural.clean.repository.UsuarioRepository;

public class CrearUsuarioUseCase {
    private final UsuarioRepository repository;

    public CrearUsuarioUseCase(UsuarioRepository repository) {
        this.repository = repository;
    }

    public void ejecutar(String nombre, String email) {
        Usuario usuario = new Usuario(nombre, email);
        repository.guardar(usuario);
    }
}
