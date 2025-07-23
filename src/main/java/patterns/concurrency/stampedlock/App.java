package patterns.concurrency.stampedlock;

public class App {
    public static void main(String[] args) throws InterruptedException {
        Point point = new Point();

        Runnable writer = () -> {
            for (int i = 0; i < 5; i++) {
                point.move(Math.random(), Math.random());
                System.out.println(Thread.currentThread().getName() + " movió el punto");
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        };

        Runnable reader = () -> {
            for (int i = 0; i < 10; i++) {
                double distance = point.distanceFromOrigin();
                System.out.println(Thread.currentThread().getName() + " leyó distancia: " + distance);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        };

        new Thread(writer, "Escritor").start();
        new Thread(reader, "Lector-1").start();
        new Thread(reader, "Lector-2").start();
    }
}
