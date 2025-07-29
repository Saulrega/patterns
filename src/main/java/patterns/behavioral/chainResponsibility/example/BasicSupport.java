package patterns.behavioral.chainResponsibility.example;

public class BasicSupport extends BaseHandler {

    @Override
    public void handle(String request) {
        if (request.equals("basic")){
            System.out.println("Basic support: Resolviendo problema básico");
            return;
        }

        System.out.println("Basic support: Pasando el problema a soporte avanzado");
        super.handle(request);
    }
}
