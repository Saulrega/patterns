package patterns.testing.objectmother;

public class UserMother {
    public static User basicUser() {
        return new User(1, "Juan Pérez", "juan@example.com");
    }

    public static User userWithoutEmail() {
        return new User(2, "Lucía Gómez", null);
    }

    public static User userWithCustomName(String name) {
        return new User(3, name, "default@example.com");
    }
}
