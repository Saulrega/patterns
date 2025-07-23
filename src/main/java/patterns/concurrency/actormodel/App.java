package patterns.concurrency.actormodel;

public class App {
    public static void main(String[] args) throws InterruptedException {
        // Creamos un actor que maneja mensajes tipo String
        Actor<String> printerActor = new Actor<>(msg -> {
            System.out.println("Actor recibió: " + msg + " (thread: " + Thread.currentThread().getName() + ")");
            try {
                Thread.sleep(500); // Simula trabajo
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Enviamos mensajes
        for (int i = 0; i < 5; i++) {
            printerActor.tell("Mensaje " + i);
        }

        System.out.println("Todos los mensajes enviados...");

        Thread.sleep(3000); // Dejamos procesar
        printerActor.shutdown();
    }
}
