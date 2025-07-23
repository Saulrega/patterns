package patterns.concurrency.readwritelock;

public class App {
    public static void main(String[] args) {
        SharedData data = new SharedData();

        Runnable reader = () -> {
            for (int i = 0; i < 5; i++) {
                int val = data.read();
                System.out.println(Thread.currentThread().getName() + " leyó: " + val);
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        };

        Runnable writer = () -> {
            for (int i = 0; i < 5; i++) {
                int newValue = (int)(Math.random() * 100);
                data.write(newValue);
                System.out.println(Thread.currentThread().getName() + " escribió: " + newValue);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        };

        new Thread(reader, "Lector-1").start();
        new Thread(reader, "Lector-2").start();
        new Thread(writer, "Escritor").start();
    }
}
