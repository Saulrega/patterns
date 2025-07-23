package patterns.architectural.frontcontroller.app;

import patterns.architectural.frontcontroller.core.*;

public class App {
    public static void main(String[] args) {
        FrontController front = new FrontController();

        front.handle(new Request("/usuario"), new Response());
        front.handle(new Request("/producto"), new Response());
        front.handle(new Request("/no-existe"), new Response());
    }
}
