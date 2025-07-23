package patterns.functional.callback;

public class AsyncProcessor {
    public void processData(String input, Callback callback) {
        new Thread(() -> {
            try {
                Thread.sleep(1000); // Simula tarea larga
                String processed = input.toUpperCase();
                callback.onComplete(processed);
            } catch (InterruptedException e) {
                callback.onComplete("Error: " + e.getMessage());
            }
        }).start();
    }
}
