package patterns.resource_management.serversession;

import java.util.LinkedList;
import java.util.Queue;

public class ServerSession {
    private final String clientId;
    private final Queue<String> messageQueue = new LinkedList<>();

    public ServerSession(String clientId) {
        this.clientId = clientId;
        System.out.println("Sesion creada para cliente: " + clientId);
    }

    public void receiveMessage(String msg) {
        messageQueue.add(msg);
        System.out.println("Mensaje recibido para " + clientId + ": " + msg);
    }

    public void processMessages() {
        while (!messageQueue.isEmpty()) {
            String msg = messageQueue.poll();
            System.out.println("Procesando mensaje de " + clientId + ": " + msg);
        }
    }

    public void close() {
        System.out.println("Sesion cerrada para cliente: " + clientId);
    }
}
