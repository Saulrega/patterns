package patterns.structural.dynamicproxy;

public class RealService implements Service {
    @Override
    public void performTask(String task) {
        System.out.println("Ejecutando tarea: " + task);
    }
}
