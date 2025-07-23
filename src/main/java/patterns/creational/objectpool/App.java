package patterns.creational.objectpool;

public class App {
    public static void main(String[] args) {
        ObjectPool<ExpensiveObject> pool = new ObjectPool<>(ExpensiveObject::new);

        ExpensiveObject obj1 = pool.borrowObject();
        obj1.use();

        ExpensiveObject obj2 = pool.borrowObject();
        obj2.use();

        pool.returnObject(obj1);
        pool.returnObject(obj2);

        ExpensiveObject obj3 = pool.borrowObject(); // debería reutilizar obj2
        obj3.use();
    }
}
