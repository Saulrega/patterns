package patterns.architectural.hexagonal.domain.ports.output;

import patterns.architectural.hexagonal.domain.Task;

import java.util.List;

public interface TaskRepository {
    void guardar(Task task);
    List<Task> obtenerTodas();
}
