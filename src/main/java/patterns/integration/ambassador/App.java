package patterns.integration.ambassador;

public class App {
    public static void main(String[] args) {
        RemoteService remote = new RemoteService();
        RemoteServiceAmbassador ambassador = new RemoteServiceAmbassador(remote);
        BusinessService business = new BusinessService(ambassador);

        business.execute();
    }
}
