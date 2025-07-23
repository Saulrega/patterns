package patterns.integration.canonicaldatamodel;

public class CanonicalCustomer {
    private final String id;
    private final String fullName;
    private final String email;

    public CanonicalCustomer(String id, String fullName, String email) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }
}
