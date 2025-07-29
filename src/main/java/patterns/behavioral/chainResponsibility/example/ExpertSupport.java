package patterns.behavioral.chainResponsibility.example;

public class ExpertSupport extends BaseHandler {

    @Override
    public void handle(String request) {
        if (request.equals("expert")){
            System.out.println("Expert support: Resolviendo problema experto");
            return;
        }

        System.out.println("Expert support: No hay nada que hacer... bye bye!");
        super.handle(request);
    }
}