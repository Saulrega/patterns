package patterns.structural.parameterobject;

public class App {
    public static void main(String[] args) {
        UserService service = new UserService();
        UserSearchParams params = new UserSearchParams(
                "Juan", 20, 40, "Argentina"
        );

        service.searchUsers(params);
    }
}
