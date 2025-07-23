package patterns.messaging.deadletterqueue;

public class Consumer {
    private final DeadLetterQueue deadLetterQueue;

    public Consumer(DeadLetterQueue dlq) {
        this.deadLetterQueue = dlq;
    }

    public void process(Message message) {
        try {
            if (message.getContent().contains("ERROR")) {
                throw new RuntimeException("Error al procesar mensaje");
            }
            System.out.println("Procesando mensaje: " + message.getContent());
        } catch (Exception e) {
            deadLetterQueue.send(message);
        }
    }
}
