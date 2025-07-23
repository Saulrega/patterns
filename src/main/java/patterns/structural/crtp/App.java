package patterns.structural.crtp;

public class App {
    public static void main(String[] args) {
        UserBuilder user = new UserBuilder()
                .withName("Carlos")
                .withAge(35);
        user.print();

        AdminBuilder admin = new AdminBuilder()
                .withName("Lucía")
                .withRole("SuperAdmin");
        admin.print();
    }
}
