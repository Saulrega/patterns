package patterns.messaging.messagedispatcher;

import java.util.HashMap;
import java.util.Map;

public class MessageDispatcher {
    private final Map<Class<? extends Message>, MessageHandler<?>> handlers = new HashMap<>();

    public <T extends Message> void registerHandler(Class<T> type, MessageHandler<T> handler) {
        handlers.put(type, handler);
    }

    public void dispatch(Message message) {
        MessageHandler handler = handlers.get(message.getClass());
        if (handler != null) {
            handler.handle(message);
        } else {
            System.out.println("No hay handler para mensaje de tipo: " + message.getClass().getSimpleName());
        }
    }
}
