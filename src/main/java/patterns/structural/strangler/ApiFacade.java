package patterns.structural.strangler;

public class ApiFacade {
    private final LegacyApi legacyApi = new LegacyApi();
    private final NewApi newApi = new NewApi();

    public String getUser(int id) {
        if (id < 1000) {
            // Aún en el legacy
            return legacyApi.getUser(id);
        } else {
            // Nuevo sistema
            return newApi.getUser(id);
        }
    }
}
