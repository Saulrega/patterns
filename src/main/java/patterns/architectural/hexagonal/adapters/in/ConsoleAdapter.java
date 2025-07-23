package patterns.architectural.hexagonal.adapters.in;

import patterns.architectural.hexagonal.domain.ports.input.TaskUseCase;

public class ConsoleAdapter {
    private final TaskUseCase taskService;

    public ConsoleAdapter(TaskUseCase taskService) {
        this.taskService = taskService;
    }

    public void ejecutar() {
        taskService.crear("1", "Estudiar Hexagonal");
        taskService.crear("2", "Refactorizar proyecto");

        System.out.println("📋 Tareas registradas:");
        taskService.listar().forEach(System.out::println);
    }
}
