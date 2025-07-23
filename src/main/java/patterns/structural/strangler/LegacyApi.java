package patterns.structural.strangler;

public class LegacyApi {
    public String getUser(int id) {
        return "Usuario Legacy con id " + id;
    }
}
