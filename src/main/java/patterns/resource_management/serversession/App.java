package patterns.resource_management.serversession;

public class App {
    public static void main(String[] args) {
        Server server = new Server();

        server.connectClient("user1");
        server.sendMessage("user1", "Hola!");
        server.sendMessage("user1", "¿Cómo estás?");
        server.processClientMessages("user1");

        server.disconnectClient("user1");
    }
}
