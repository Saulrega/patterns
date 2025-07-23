package patterns.architectural.clean.repository;

import patterns.architectural.clean.entities.Usuario;

public interface UsuarioRepository {
    void guardar(Usuario usuario);
}
