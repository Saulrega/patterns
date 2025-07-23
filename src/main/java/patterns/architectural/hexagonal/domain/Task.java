package patterns.architectural.hexagonal.domain;

public class Task {
    private final String id;
    private final String descripcion;

    public Task(String id, String descripcion) {
        this.id = id;
        this.descripcion = descripcion;
    }

    public String getId() { return id; }
    public String getDescripcion() { return descripcion; }

    @Override
    public String toString() {
        return "Task{id='" + id + "', descripcion='" + descripcion + "'}";
    }
}
