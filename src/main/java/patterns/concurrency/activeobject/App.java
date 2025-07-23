package patterns.concurrency.activeobject;

public class App {
    public static void main(String[] args) throws InterruptedException {
        ActiveObject activeObject = new ActiveObject();

        for (int i = 0; i < 5; i++) {
            activeObject.doSomething("Tarea " + i);
        }

        System.out.println("Todas las tareas enviadas al ActiveObject...");

        Thread.sleep(3000);
        activeObject.shutdown();
    }
}
