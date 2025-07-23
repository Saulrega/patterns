package patterns.concurrency.doublechecked;

public class DoubleCheckedSingleton {
    private static volatile DoubleCheckedSingleton instance;

    private DoubleCheckedSingleton() {
        System.out.println("Instancia creada: " + Thread.currentThread().getName());
    }

    public static DoubleCheckedSingleton getInstance() {
        if (instance == null) { // primer check (sin bloqueo)
            synchronized (DoubleCheckedSingleton.class) {
                if (instance == null) { // segundo check (con bloqueo)
                    instance = new DoubleCheckedSingleton();
                }
            }
        }
        return instance;
    }

    public void doSomething() {
        System.out.println("Ejecutando operación en instancia: " + Thread.currentThread().getName());
    }
}
