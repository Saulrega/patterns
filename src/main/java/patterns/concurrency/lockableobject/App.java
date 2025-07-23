package patterns.concurrency.lockableobject;

public class App {
    public static void main(String[] args) {
        LockableResource resource = new LockableResource();

        Runnable task = () -> {
            while (true) {
                if (resource.tryLock()) {
                    try {
                        resource.increment();
                        Thread.sleep(300);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    } finally {
                        resource.unlock();
                    }
                    break;
                } else {
                    System.out.println(Thread.currentThread().getName() + " esperando para lock...");
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        };

        for (int i = 0; i < 3; i++) {
            new Thread(task, "Thread-" + i).start();
        }
    }
}
