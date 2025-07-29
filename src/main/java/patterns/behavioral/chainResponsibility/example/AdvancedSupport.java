package patterns.behavioral.chainResponsibility.example;

public class AdvancedSupport extends BaseHandler {

    @Override
    public void handle(String request) {
        if (request.equals("advanced")){
            System.out.println("Advanced support: Resolviendo problema avanzado");
            return;
        }

        System.out.println("Advanced support: Pasando el problema a soporte avanzado");
        super.handle(request);
    }
}