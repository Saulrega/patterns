package patterns.creational.objectpool;

public class ExpensiveObject implements Poolable {
    private static int counter = 0;
    private final int id;

    public ExpensiveObject() {
        this.id = ++counter;
        System.out.println("Creando objeto costoso #" + id);
    }

    public void use() {
        System.out.println("Usando objeto #" + id);
    }

    @Override
    public void reset() {
        System.out.println("Reset objeto #" + id);
    }
}
