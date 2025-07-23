package patterns.messaging.exactlyonce;

import java.util.HashSet;
import java.util.Set;

public class ExactlyOnceConsumer {
    private final Set<String> processedIds = new HashSet<>();

    public void process(Message message) {
        if (processedIds.contains(message.getId())) {
            System.out.println("Mensaje duplicado detectado, ignorando -> " + message.getId());
            return;
        }

        // Simula procesamiento
        System.out.println("Procesando mensaje: " + message.getId() + " -> " + message.getContent());
        processedIds.add(message.getId());
    }
}
