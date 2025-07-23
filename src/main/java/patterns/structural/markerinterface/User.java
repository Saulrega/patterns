package patterns.structural.markerinterface;

public class User implements Auditable {
    private final String username;

    public User(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}
