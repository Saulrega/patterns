package patterns.resource_management.serversession;

import java.util.HashMap;
import java.util.Map;

public class Server {
    private final Map<String, ServerSession> sessions = new HashMap<>();

    public void connectClient(String clientId) {
        sessions.put(clientId, new ServerSession(clientId));
    }

    public void disconnectClient(String clientId) {
        ServerSession session = sessions.remove(clientId);
        if (session != null) {
            session.close();
        }
    }

    public void sendMessage(String clientId, String message) {
        ServerSession session = sessions.get(clientId);
        if (session != null) {
            session.receiveMessage(message);
        }
    }

    public void processClientMessages(String clientId) {
        ServerSession session = sessions.get(clientId);
        if (session != null) {
            session.processMessages();
        }
    }
}
