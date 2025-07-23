package patterns.architectural.servicetoworker.app;

import patterns.architectural.servicetoworker.core.*;

public class App {
    public static void main(String[] args) {
        Dispatcher dispatcher = new Dispatcher();
        Response response = new Response();

        dispatcher.handle(new Request("/producto"), response);
        dispatcher.handle(new Request("/cliente"), response);
        dispatcher.handle(new Request("/no-existe"), response);
    }
}
