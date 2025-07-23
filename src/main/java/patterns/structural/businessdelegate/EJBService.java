package patterns.structural.businessdelegate;

public class EJBService implements BusinessService {
    @Override
    public void doProcessing() {
        System.out.println("Procesando tarea con EJBService");
    }
}
