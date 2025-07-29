package patterns.behavioral.chainResponsibility.example;

public class BaseHandler implements Handler{

    private Handler nextHandler;

    @Override
    public Handler setNext(Handler handler) {
        this.nextHandler = handler;
        return nextHandler;
    }

    @Override
    public void handle(String request) {
        if ( this.nextHandler != null ){
            this.nextHandler.handle(request);
        }
    }
}
