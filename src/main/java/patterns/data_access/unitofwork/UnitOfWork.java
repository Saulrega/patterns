package patterns.data_access.unitofwork;

import java.util.*;

public class UnitOfWork {
    private final Set<Cliente> nuevos = new HashSet<>();
    private final Set<Cliente> modificados = new HashSet<>();
    private final Set<Cliente> eliminados = new HashSet<>();
    private final ClienteRepository repo;

    public UnitOfWork(ClienteRepository repo) {
        this.repo = repo;
    }

    public void registrarNuevo(Cliente cliente) {
        nuevos.add(cliente);
    }

    public void registrarModificado(Cliente cliente) {
        if (!nuevos.contains(cliente)) {
            modificados.add(cliente);
        }
    }

    public void registrarEliminado(Cliente cliente) {
        if (nuevos.remove(cliente)) return;
        modificados.remove(cliente);
        eliminados.add(cliente);
    }

    public void commit() {
        nuevos.forEach(repo::insertar);
        modificados.forEach(repo::actualizar);
        eliminados.forEach(repo::eliminar);
        limpiar();
    }

    private void limpiar() {
        nuevos.clear();
        modificados.clear();
        eliminados.clear();
    }
}

