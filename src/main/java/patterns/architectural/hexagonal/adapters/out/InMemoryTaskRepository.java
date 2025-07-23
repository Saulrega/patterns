package patterns.architectural.hexagonal.adapters.out;

import patterns.architectural.hexagonal.domain.Task;
import patterns.architectural.hexagonal.domain.ports.output.TaskRepository;

import java.util.*;

public class InMemoryTaskRepository implements TaskRepository {
    private final Map<String, Task> db = new HashMap<>();

    @Override
    public void guardar(Task task) {
        db.put(task.getId(), task);
    }

    @Override
    public List<Task> obtenerTodas() {
        return new ArrayList<>(db.values());
    }
}
