package patterns.integration.ambassador;

public class BusinessService {
    private final RemoteServiceAmbassador ambassador;

    public BusinessService(RemoteServiceAmbassador ambassador) {
        this.ambassador = ambassador;
    }

    public void execute() {
        String result = ambassador.safeCall();
        System.out.println("Resultado final -> " + result);
    }
}
