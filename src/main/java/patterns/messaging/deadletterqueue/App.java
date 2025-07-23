package patterns.messaging.deadletterqueue;

public class App {
    public static void main(String[] args) {
        MainQueue mainQueue = new MainQueue();
        DeadLetterQueue deadLetterQueue = new DeadLetterQueue();
        Consumer consumer = new Consumer(deadLetterQueue);

        // Enviar mensajes
        mainQueue.send(new Message("Mensaje 1"));
        mainQueue.send(new Message("ERROR: Mensaje corrupto"));
        mainQueue.send(new Message("Mensaje 2"));

        // Procesar
        while (mainQueue.hasMessages()) {
            Message msg = mainQueue.receive();
            consumer.process(msg);
        }

        System.out.println("\nMensajes en Dead Letter Queue:");
        while (deadLetterQueue.hasMessages()) {
            Message dlqMsg = deadLetterQueue.receive();
            System.out.println(dlqMsg.getContent());
        }
    }
}
