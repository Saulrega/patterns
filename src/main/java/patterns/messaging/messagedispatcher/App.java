package patterns.messaging.messagedispatcher;

public class App {
    public static void main(String[] args) {
        MessageDispatcher dispatcher = new MessageDispatcher();

        // Registrar handlers
        dispatcher.registerHandler(TextMessage.class, (TextMessage msg) ->
                System.out.println("Procesando mensaje de texto: " + msg.getText())
        );

        dispatcher.registerHandler(ImageMessage.class, (ImageMessage msg) ->
                System.out.println("Procesando imagen desde: " + msg.getImageUrl())
        );

        // Simula mensajes entrantes
        dispatcher.dispatch(new TextMessage("Hola mundo!"));
        dispatcher.dispatch(new ImageMessage("http://ejemplo.com/imagen.png"));
        dispatcher.dispatch(new Message() {}); // mensaje desconocido
    }
}
