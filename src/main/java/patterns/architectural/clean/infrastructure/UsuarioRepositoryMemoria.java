package patterns.architectural.clean.infrastructure;

import patterns.architectural.clean.entities.Usuario;
import patterns.architectural.clean.repository.UsuarioRepository;

import java.util.ArrayList;
import java.util.List;

public class UsuarioRepositoryMemoria implements UsuarioRepository {
    private final List<Usuario> baseDatos = new ArrayList<>();

    @Override
    public void guardar(Usuario usuario) {
        baseDatos.add(usuario);
        System.out.println("Usuario guardado en memoria: " + usuario);
    }

    public List<Usuario> obtenerTodos() {
        return baseDatos;
    }
}
