package patterns.behavioral.datamapper;

import java.util.Map;

public class UsuarioMapper {
    private final Map<Integer, String> tablaUsuarios;

    public UsuarioMapper(Map<Integer, String> tablaUsuarios) {
        this.tablaUsuarios = tablaUsuarios;
    }

    public Usuario buscarPorId(int id) {
        String nombre = tablaUsuarios.get(id);
        if (nombre != null) {
            return new Usuario(id, nombre);
        }
        return null;
    }

    public void insertar(Usuario usuario) {
        tablaUsuarios.put(usuario.getId(), usuario.getNombre());
    }

    public void eliminar(Usuario usuario) {
        tablaUsuarios.remove(usuario.getId());
    }

    public void actualizar(Usuario usuario) {
        tablaUsuarios.put(usuario.getId(), usuario.getNombre());
    }
}

