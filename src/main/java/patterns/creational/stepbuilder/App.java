package patterns.creational.stepbuilder;

public class App {
    public static void main(String[] args) {
        User user = User.builder()
                .name("Juan")
                .age(30)
                .email("juan@mail.com")
                .build();

        user.print();
    }
}
