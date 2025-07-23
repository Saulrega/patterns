package patterns.architectural.hexagonal.app;

import patterns.architectural.hexagonal.adapters.in.ConsoleAdapter;
import patterns.architectural.hexagonal.adapters.out.InMemoryTaskRepository;
import patterns.architectural.hexagonal.domain.TaskService;

public class App {
    public static void main(String[] args) {
        var repo = new InMemoryTaskRepository();
        var service = new TaskService(repo);
        var console = new ConsoleAdapter(service);

        console.ejecutar();
    }
}
