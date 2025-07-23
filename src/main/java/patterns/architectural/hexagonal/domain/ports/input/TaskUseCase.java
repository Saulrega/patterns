package patterns.architectural.hexagonal.domain.ports.input;

import patterns.architectural.hexagonal.domain.Task;

import java.util.List;

public interface TaskUseCase {
    void crear(String id, String descripcion);
    List<Task> listar();
}
