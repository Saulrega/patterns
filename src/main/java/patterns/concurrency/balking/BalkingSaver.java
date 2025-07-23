package patterns.concurrency.balking;

public class BalkingSaver {
    private boolean saving = false;

    public synchronized void save() {
        if (saving) {
            System.out.println("Ya se está guardando... ignorando operación (balking)");
            return;
        }

        saving = true;
        new Thread(() -> {
            try {
                System.out.println("Guardando datos...");
                Thread.sleep(1000); // simula operación de guardado
                System.out.println("Guardado completo");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                synchronized (BalkingSaver.this) {
                    saving = false;
                }
            }
        }).start();
    }
}
