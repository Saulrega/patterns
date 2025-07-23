package patterns.architectural.hexagonal.domain;

import patterns.architectural.hexagonal.domain.ports.input.TaskUseCase;
import patterns.architectural.hexagonal.domain.ports.output.TaskRepository;

import java.util.List;

public class TaskService implements TaskUseCase {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    @Override
    public void crear(String id, String descripcion) {
        repository.guardar(new Task(id, descripcion));
    }

    @Override
    public List<Task> listar() {
        return repository.obtenerTodas();
    }
}
